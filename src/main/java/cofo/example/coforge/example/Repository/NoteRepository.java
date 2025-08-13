package cofo.example.coforge.example.Repository;

import org.springframework.data.repository.CrudRepository;

import cofo.example.coforge.example.Entity.NoteEntity;

public interface NoteRepository extends CrudRepository<NoteEntity, Long> {
}
