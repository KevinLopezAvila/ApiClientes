import org.hibernate.jdbc.Expectation;
import org.springframework.stereotype.Service;

@Service
public class ClientesServices {
    private final ClientesRepositoy repository;

    public  ClientesServices(ClientesRepositoy repository) {
        this.repository = repository;
    }

    public List<ClientesEntity> obtenerLista(){
        return repository.findAll();
    }


    public Long findById(Long id){
        return repository.findById();
    }

    
    public ClientesEntity save(ClientesEntity cliente){
        try {
            return repository.save(cliente);
        } catch (Exception e) {
            throw new Exception("No fue posible guardar el cliente");
        }
        
    }


}
