package br.edu.infnet.andremottaapi.clients;

import br.edu.infnet.andremottaapi.domain.Address;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "viacep", url = "${api.viacep.url}")
public interface ViaCepFeignClient {

    @GetMapping("/{cep}/json/")
    Address findByCep(@PathVariable("cep") String cep);
}
