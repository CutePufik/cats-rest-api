package com.example.rest.controller;


import com.example.rest.dto.CatDTO;
import com.example.rest.entity.Cat;
import com.example.rest.repository.CatRepository;
import com.example.rest.service.MailSenderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.SneakyThrows;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Tag(name = "main_methods")
@RestController
public class MainController {

    private static final Logger log = LoggerFactory.getLogger(MainController.class);

    private final CatRepository catRepository;
    private final MailSenderService mailSender;

    public MainController(CatRepository catRepository, MailSenderService mailSender) {
        this.catRepository = catRepository;
        this.mailSender = mailSender;
    }

    @Operation(
            summary = "Кладёт нового кота в базу",
            description = "Получает DTO кота и сохраняет сущность в базу"
    )
    @PostMapping("/api/add")
    public Cat addCat(@RequestBody CatDTO catDTO){
        Cat cat = Cat.builder().age(catDTO.getAge()).weight(catDTO.getWeight()).name(catDTO.getName()).build();
        return catRepository.save(cat);
    }

    @SneakyThrows
    @Operation(
            summary = "Получить всех котов",
            description = "Возвращает список всех сущностей `Cat` из базы данных"
    )
    @GetMapping("/api/all")
    public List<Cat> getAll(){
        List<Cat> cats = catRepository.findAll();


        return cats;
    }

    @Operation(
            summary = "Получить кота по id",
            description = "Ищет кота по `id` и возвращает найденную сущность"
    )
    @GetMapping("api")
    public Cat getCat(@Parameter(description = "Идентификатор кота", required = true)
                       @RequestParam int id){
        return catRepository.findById(id).orElseThrow();
    }

    @Operation(
            summary = "Удалить кота по id",
            description = "Удаляет сущность `Cat` по `id` из базы данных"
    )
    @DeleteMapping("/api")
    public void deleteCat(@Parameter(description = "Идентификатор кота", required = true)
                           @RequestParam int id){
        catRepository.deleteById(id);
    }

    @Operation(
            summary = "Обновить кота",
            description = "Принимает сущность `Cat` и сохраняет её. Если кота с таким `id` нет — возвращает `No such row`"
    )
    @PutMapping("/api")
    public String changeCat(@RequestBody Cat cat){
        if(!catRepository.existsById(cat.getId())){
            return "No such row";
        }
        return catRepository.save(cat).toString();
    }

    @Operation(
            summary = "Отправить email от кота",
            description = "Находит кота по `id` и отправляет email, используя имя найденного кота"
    )
    @GetMapping("/hello")
    public void sayHelloFromCat(@Parameter(description = "Идентификатор кота", required = true)
                                 @RequestParam int id){

        var cat = catRepository.findById(id).orElseThrow();

        mailSender.send(
                "pavel@gmail.com",
                "Hello from Kitten",
                "Hello, my name is "+ cat.getName() + " ." + " Have a nice day!"
        );
    }


}
