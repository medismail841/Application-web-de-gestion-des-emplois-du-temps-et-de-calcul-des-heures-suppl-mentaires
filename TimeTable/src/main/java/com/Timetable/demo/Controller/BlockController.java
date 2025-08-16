package com.Timetable.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Timetable.demo.Model.Block;
import com.Timetable.demo.Model.Classroom;
import com.Timetable.demo.Repository.BlockRepository;
import com.Timetable.demo.exception.ResourceNotFound;


@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class BlockController {

    @Autowired
    private BlockRepository blockRepository;
    
 // Get all teachers
    @GetMapping("/blocks")
    public List<Block> getAllblocks() {
        return blockRepository.findAll();
    }
 // Create teacher
    @PostMapping("/blocks")
    public Block createblocks(@RequestBody Block block) {
        return blockRepository.save(block);
    }
    @GetMapping("/blocks/{id}")
    public Block getBlockById(@PathVariable Long id) {
        return blockRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("block not found with ID: " + id));
    }
    @PutMapping("/blocks/{id}")
    public ResponseEntity<Block> updateBlock(@PathVariable Long id, @RequestBody Block blockDetails) {
        Block block = blockRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Block not found with ID: " + id));

        block.setBlockname(blockDetails.getBlockname());

        // Ajouter la mise à jour de l'institut :
        block.setInstitut(blockDetails.getInstitut());

        Block updatedBlock = blockRepository.save(block);
        return ResponseEntity.ok(updatedBlock);
    }

    @DeleteMapping("/blocks/{id}")
    public ResponseEntity<?> deleteBlock(@PathVariable Long id) {
        Block block = blockRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Block not found with ID: " + id));

        blockRepository.delete(block);

        return ResponseEntity.ok().build();
    }
    @GetMapping("/blocks/{id}/classrooms")
    public List<Classroom> getClassroomsByBlockId(@PathVariable Long id) {
        // Retrieve the classrooms associated with the block ID
        List<Classroom> classrooms = blockRepository.findClassroomsByBlockId(id);

        return classrooms;
    }
    
}
