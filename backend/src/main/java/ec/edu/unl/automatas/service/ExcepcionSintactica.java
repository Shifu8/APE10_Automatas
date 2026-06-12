package ec.edu.unl.automatas.service;

import ec.edu.unl.automatas.model.ErrorAnalisis;

public class ExcepcionSintactica extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final ErrorAnalisis error;

    public ExcepcionSintactica(ErrorAnalisis error) {
        super(error.mensaje());
        this.error = error;
    }

    public ErrorAnalisis getError() {
        return error;
    }
}
