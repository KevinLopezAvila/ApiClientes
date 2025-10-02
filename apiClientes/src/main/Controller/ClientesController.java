import java.security.Timestamp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/prueba/")
public class ClientesController {

    @Autowired
    private ResponseDTO response;

    private final ClientesService clientesService;
    private final PedidosServices pedidosServices;

    public ClientesController(ClientesService clientesService, PedidosServices pedidosServices){
        this.clientesService = clientesService;
        this.pedidosServices = pedidosServices;
    }

    @PostMapping("post/clientes")
    public ResponseDTO crearCliente(@RequestBody ClientesEntity entity) {
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        try {
            boolean guardo = clientesService.save(entity);
            if (guardo){
                response.setMensaje("Cliente registrado con exito.");
                response.setTime(timestamp);
            }
            return response;
        } catch (Exception e) {
            throw new Exception("Error al registrar el cliente");
        }
    }
    
    @GetMapping("get/clientes")    
    public List<ClientesEntity> obtenerListaClientes(){
        return clientesService.obtenerLista();
    }

    @PostMapping("post/pedidos")
    public ResponseDTO crearPedidos(@RequestBody PedidosEntity entity) {
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        try {
            boolean guardo = PedidosService.save(entity);
            if (guardo){
                response.setMensaje("Pedido Realizado con exito.");
                response.setTime(timestamp);
            }
            return response;
        } catch (Exception e) {
            throw new Exception("Error al realizar pedido");
        }
        
    }
    
    @GetMapping("get/pedidos")    
    public List<PedidosEntity> obtenerLisPedidos(){
        return clientesService.obtenerLista();
    }

}
