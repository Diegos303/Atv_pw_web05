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
public class ClienteController {
    
    @Autowired
    Cliente obj;
    @GetMapping("/cliente/{id}")
    public Cliente carregar(@PathVariable int id){
        obj.setId(id);
        obj.setNome("Diego Souza");
        obj.setEmail("diego@gmail.com");
        obj.setTelefone("119999999");
        obj.setDocumento("524762727");
        obj.setLogradouro("Rua 2");
        obj.setSenha("1234");
        return obj;
    }

    @PostMapping("/cliente")
    public Retorno gravar(@RequestBody Cliente novo){
    
        var r = new Retorno();
        r.setMensagem("Cliente gravado com sucesso");
        return r;
    }

    @GetMapping("/cliente/vitrine")
    public List<Cliente> retornaVitrine(){
        return new ArrayList<Cliente>();
    }

}
