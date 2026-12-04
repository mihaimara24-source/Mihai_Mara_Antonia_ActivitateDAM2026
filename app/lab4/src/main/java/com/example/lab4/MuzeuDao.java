package com.example.lab4;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface MuzeuDao {

    @Insert
    long insert(MuzeuMaritim muzeu);

    @Query("SELECT * FROM muzee")
    List<MuzeuMaritim> getAll();

    @Query("SELECT * FROM muzee WHERE id = :id")
    MuzeuMaritim getById(long id);

    @Update
    void update(MuzeuMaritim muzeu);

    @Delete
    void delete(MuzeuMaritim muzeu);
}