import java.io.Serializable;
import java.security.Timestamp;

public class ResponseDTO implements Serializable {
    private static final long serialVersionUID = 420249098L;

    private String mensaje;
    private Timestamp time;
    public static long getSerialversionuid() {
        return serialVersionUID;
    }
    public String getMensaje() {
        return mensaje;
    }
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
    public Timestamp getTime() {
        return time;
    }
    public void setTime(Timestamp time) {
        this.time = time;
    }

    
}
