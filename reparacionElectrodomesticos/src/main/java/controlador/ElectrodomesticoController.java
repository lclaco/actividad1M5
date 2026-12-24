package controlador;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.naming.NamingException;

import dao.ClienteDAO;
import dao.ClienteDAOImp;
import dao.ElectrodomesticoDAO;
import dao.ElectrodomesticoDAOImp;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Electrodomestico;
import modelo.Cliente;


public class ElectrodomesticoController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private ElectrodomesticoDAO electrodomesticoDAO;
	private ClienteDAO clienteDAO;
	
    public ElectrodomesticoController() {
        super();
    }
    
    @Override
	public void init() throws ServletException {
		super.init();		
		this.clienteDAO = new ClienteDAOImp();
		this.electrodomesticoDAO = new ElectrodomesticoDAOImp(this.clienteDAO);
	}

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String accion = request.getParameter("accion");
		if (accion == null) accion = "listar";
		String vistaJSP = "";
		
		switch (accion) {
			case "eliminar":
				try {
					int electrodomesticoId = Integer.parseInt( request.getParameter("id") );
					electrodomesticoDAO.deleteElectrodomestico(electrodomesticoId);
					response.sendRedirect(request.getContextPath() + "/ElectrodomesticoController?accion=listar");
				} catch (SQLException sqle) {
					sqle.printStackTrace();
					response.sendError(500);
				} catch (NamingException ne) {
					ne.printStackTrace();
					response.sendError(500);
				}				
				break;
			case "listar":
				List<Electrodomestico>  electrodomesticos 	= null;
				try {
					electrodomesticos 	= electrodomesticoDAO.findAllElectrodomesticos();
				} catch(Exception e) {
					e.printStackTrace();
					try {
						response.sendError(500);
					} catch (IOException e1) {
						
						e1.printStackTrace();
					}
					return;
				}
				request.setAttribute("electrodomestico", electrodomesticos);
				request.setAttribute("electrodomesticos", electrodomesticos);
				try {
					request.getRequestDispatcher("/WEB-INF/jsp/vista/electrodomestico/electrodomestico-listado.jsp").forward(request, response);
				} catch (ServletException | IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				break;
			case "editar":
				try {
					int id = Integer.parseInt(request.getParameter("id"));
					Electrodomestico electrodomestico = electrodomesticoDAO.findElectrodomesticoById(id);
					if (electrodomestico == null) {
						response.sendError(404);
						return;
					}
					request.setAttribute("electrodomestico", electrodomestico);
				} catch (NumberFormatException e) {
					response.sendError(400);
					return;
				} catch (SQLException | NamingException e) {
					response.sendError(500);
					return;
				}
				// El formulario también se usa para editar.
			case "form":
				try {
					request.setAttribute("clientes", clienteDAO.findAllClientes());
				} catch (SQLException | NamingException e) {
					response.sendError(500);
					return;
				}
				vistaJSP = "/WEB-INF/jsp/vista/electrodomestico/electrodomestico-form.jsp";
				request
					.getRequestDispatcher(vistaJSP)
					.forward(request, response)
				;
				break;
			
			default:
				response.sendError(404);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = 0;
		try {
			id = Integer.parseInt( request.getParameter("id") );
		} catch (NumberFormatException e) {
			System.err.println("id se setea a 0 de manera automática.");
		}
		
		String nombre = request.getParameter("nombre");
		String falla = request.getParameter("falla");
		Cliente cliente;
		try {
			cliente = clienteDAO.findClienteById(Integer.parseInt(request.getParameter("cliente_id")));
		} catch (NumberFormatException e) {
			response.sendError(400, "Cliente no válido");
			return;
		} catch (SQLException | NamingException e) {
			response.sendError(500);
			return;
		}
		if (nombre == null || nombre.isBlank() || falla == null || falla.isBlank() || cliente == null) {
			response.sendError(400, "Nombre, falla y cliente son obligatorios");
			return;
		}
		
		if(id == 0) {
			
			Electrodomestico electrodomesticoNuevo = new Electrodomestico(nombre, falla, cliente);
			try {
				electrodomesticoDAO.createElectrodomestico(electrodomesticoNuevo);
				response.sendRedirect(request.getContextPath() + "/ElectrodomesticoController?accion=listar");
			} catch (SQLException | NamingException e) {				
				e.printStackTrace();
				response.sendError(500);
			}
		} else {
			
			Electrodomestico electrodomesticoEditar = new Electrodomestico(id, nombre, falla, cliente);
			try {
				electrodomesticoDAO.editElectrodomestico(electrodomesticoEditar);
				response.sendRedirect(request.getContextPath() + "/ElectrodomesticoController?accion=listar");
			} catch (SQLException | NamingException e) {
				e.printStackTrace();
				response.sendError(500);
			}
		} 
	}	
}