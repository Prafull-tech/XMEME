package com.crio.starter.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.crio.starter.model.Meme;
import com.crio.starter.repository.MemeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class MemeService {
    
    @Autowired
    private MemeRepository memeRepository;

    public Meme createMeme(Meme meme){
        try {
            return memeRepository.save(meme);
        } catch (Exception e) {
            //TODO: handle exception
            return null;
        }
        
    }

    public List<Meme> getAllMemes(){
        List<Meme> list = memeRepository.findAll(Sort.by(Sort.Direction.DESC, "id")).stream()
              .limit(100)
              .collect(Collectors.toList());
        return list;
    }

    public Meme getMemesById(String id){
        Optional<Meme> resp = memeRepository.findById(id);
        if(resp.isPresent()){
            return resp.get();
        }
        return null;
    }

    public Meme updateMeme(String id,Meme meme){
       Meme exist = getMemesById(id);
       exist.setName(meme.getName());
       exist.setCaption(meme.getCaption());
       exist.setUrl(meme.getUrl());
       return memeRepository.save(exist);
    } 
 
    public void deleteMeme(String id){
        memeRepository.deleteById(id);
    } 


    public void flusMeme(){
        memeRepository.deleteAll();
    } 

    public boolean existsByNameAndUrlAndCaption(String name, String url, String caption){
        return memeRepository.existsByNameAndUrlAndCaption(name, url,caption);
    }
}
