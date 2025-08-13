package cofo.example.coforge.example.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cofo.example.coforge.example.Entity.NoteEntity;
import cofo.example.coforge.example.Services.NoteService;

import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteController {

	@Autowired
	private NoteService noteService;

	@GetMapping
	public List<NoteEntity> getAllNotes() {
		return noteService.getAllNotes();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Object> getNoteById(@PathVariable Long id) {
		NoteEntity note = noteService.getNoteById(id);
		if (note != null) {
			return new ResponseEntity<>(note, HttpStatus.OK);
		} else {
			// If note with the specified ID is not found, return a custom error message

			String errorMessage = "Note with ID " + id + " not available";
			return new ResponseEntity<>(errorMessage, HttpStatus.NOT_FOUND);
		}
	}

	@PostMapping
	public void addNote(@RequestBody NoteEntity note) {
		noteService.addNote(note);
	}

	@PutMapping("/{id}")
	public void updateNote(@PathVariable Long id, @RequestBody NoteEntity note) {
		noteService.updateNote(id, note);
	}

	@DeleteMapping("/{id}")
	public void deleteNote(@PathVariable Long id) {
		noteService.deleteNote(id);
	}
}
