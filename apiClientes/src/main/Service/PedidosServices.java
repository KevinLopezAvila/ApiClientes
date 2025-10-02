import org.springframework.stereotype.Service;

@Service
public class PedidosServices {
    private final PedidosRepository repository;

    public  PedidosServices(PedidosRepository repository) {
        this.repository = repository;
    }

    public List<PedidosEntity> obtenerLista(){
        return repository.findAll();
    }


    public Long findById(Long id){
        return repository.findById();
    }

    public PedidosEntity save(PedidosEntity pedidos){
        try {
            return repository.save(pedidos);
        } catch (Exception e) {
            throw new Exception("No fue posible crear el pedido");
        }
        
    }
}
