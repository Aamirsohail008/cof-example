package cofo.example.coforge.example.Services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cofo.example.coforge.example.Entity.NoteEntity;
import cofo.example.coforge.example.Repository.NoteRepository;

import java.util.List;
import java.util.Optional;

@Service
public class NoteServiceImpl implements NoteService {

 @Autowired
 private NoteRepository noteRepository;

 @Override
 public List<NoteEntity> getAllNotes() {
     
     return (List<NoteEntity>) noteRepository.findAll();
 }

 @Override
 public NoteEntity getNoteById(Long id) {


     Optional<NoteEntity> optionalNote = noteRepository.findById(id);
     return optionalNote.orElse(null);
 }

 @Override
 public void addNote(NoteEntity note) {


     noteRepository.save(note);
 }

 @Override
 public void updateNote(Long id, NoteEntity note) {


     Optional<NoteEntity> optionalNote = noteRepository.findById(id);
     if (optionalNote.isPresent()) {
    	 								// Update the properties of the existing note with the new values
         NoteEntity existingNote = optionalNote.get();
         existingNote.setTitle(note.getTitle());
         existingNote.setContent(note.getContent());
         noteRepository.save(existingNote);
     }
 }

 @Override
 public void deleteNote(Long id) {

     noteRepository.deleteById(id);
 }
}
