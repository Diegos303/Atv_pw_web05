package fatec.ads.loja;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class PedidoController {
    @Autowired
    Pedido obj;

    @GetMapping("/pedido/{id}")
    public Pedido carregar(@PathVariable int id) {

        obj.setCodigo(id);
        obj.setCliente(1);
        obj.setData("29/04/2026");
        obj.setValorTotal(350.00);
        obj.setStatus("Aguardando Pagamento");

        return obj;
    }

    @PostMapping("/pedido")
    public Retorno gravar(@RequestBody Pedido novo) {

        var r = new Retorno();
        r.setMensagem("Pedido gravado com sucesso");

        return r;
    }

    @GetMapping("/pedido")
    public List<Pedido> listar() {
        return new ArrayList<Pedido>();
    }





}
