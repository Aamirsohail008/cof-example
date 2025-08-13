package cofo.example.coforge.example.Services;

import java.util.List;

import cofo.example.coforge.example.Entity.NoteEntity;

public interface NoteService {

	List<NoteEntity> getAllNotes();

	NoteEntity getNoteById(Long id);

	void addNote(NoteEntity note);

	void updateNote(Long id, NoteEntity note);

	void deleteNote(Long id);
}
