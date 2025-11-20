package com.crio.starter.controller;

import com.crio.starter.exchange.MemeDto;
import com.crio.starter.model.Meme;
import com.crio.starter.service.MemeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/memes")
public class MemeController {

    @Autowired
    private final MemeService memeService;

    public MemeController(MemeService memeService) {
        this.memeService = memeService;
    }

    @PostMapping
    public ResponseEntity<?> createMeme(@RequestBody Meme meme) {
        ResponseEntity valid = validateInput(meme);
        if(null != valid){
            return valid;
        }
        // valid = fetchMemeById(meme.getId());
        // if(valid.getStatusCode().is2xxSuccessful()){
        //     ResponseEntity.status(HttpStatus.CONFLICT);
        // }
        boolean exist = memeService.existsByNameAndUrlAndCaption(meme.getName(), meme.getUrl(), meme.getCaption());
        if(exist){
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
        Meme resp = memeService.createMeme(meme);
        if (null != resp)
            return new ResponseEntity<>(new MemeDto(resp.getId()), HttpStatus.ACCEPTED);
        else
            return new ResponseEntity<>(new MemeDto(), HttpStatus.ACCEPTED);
    }


    @GetMapping
    public ResponseEntity<?> getAllMemes() {
        return ResponseEntity.ok().body(memeService.getAllMemes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Meme> fetchMemeById(@PathVariable String id) {

        Meme resp = memeService.getMemesById(id);
        if(null == resp){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(resp, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Meme> updateMeme(@PathVariable String id, @RequestBody Meme meme) {
        return new ResponseEntity<>(memeService.updateMeme(id, meme), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public void deleteMeme(@PathVariable String id) {
        memeService.deleteMeme(id);
    }

    @GetMapping("/flushMeme")
    public void deleteMeme() {
        memeService.flusMeme();
    }

    private ResponseEntity<?> validateInput(Meme meme) {
        boolean errro = false;
        if (meme.getName() == null) {
            errro = true;
        }
        if (meme.getUrl() == null) {
            errro = true;
        }
        if (meme.getCaption() == null) {
            errro = true;
        }
        if (errro)
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        return null;
    }

}
