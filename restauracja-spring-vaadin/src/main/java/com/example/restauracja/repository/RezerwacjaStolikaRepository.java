package com.example.restauracja.repository;
        import com.example.restauracja.model.RezerwacjaStolika; import org.springframework.data.jpa.repository.JpaRepository;
        public interface RezerwacjaStolikaRepository extends JpaRepository<RezerwacjaStolika,Long>{}