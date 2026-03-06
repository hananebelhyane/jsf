package com.example.beans;

import com.example.model.Student;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@ManagedBean(name = "studentBean")
@SessionScoped
public class StudentBean implements Serializable {

    private List<Student> students = new ArrayList<>();
    private Student newStudent = new Student();
    private Student selectedStudent;

    // Getters et Setters
    public List<Student> getStudents() {
        return students;
    }

    public Student getNewStudent() {
        return newStudent;
    }

    public void setNewStudent(Student newStudent) {
        this.newStudent = newStudent;
    }

    public Student getSelectedStudent() {
        return selectedStudent;
    }

    public void setSelectedStudent(Student selectedStudent) {
        this.selectedStudent = selectedStudent;
    }

    // Ajouter un étudiant
    public String addStudent() {
        if (newStudent.getNom() != null && !newStudent.getNom().isEmpty()) {
            students.add(new Student(
                    newStudent.getNom(),
                    newStudent.getPrenom(),
                    newStudent.getEmail(),
                    newStudent.getCne()
            ));
            newStudent = new Student(); // Reset formulaire
        }
        return null; // Reste sur la même page
    }

    // Préparer la modification (mode édition)
    public String editStudent(Student student) {
        selectedStudent = student;
        return null;
    }

    // Sauvegarder la modification
    public String updateStudent() {
        selectedStudent = null; // Quitter le mode édition
        return null;
    }

    // Annuler l'édition
    public String cancelEdit() {
        selectedStudent = null;
        return null;
    }

    // Supprimer un étudiant
    public String deleteStudent(Student student) {
        students.remove(student);
        if (selectedStudent == student) {
            selectedStudent = null; // Si on supprime l'étudiant en cours d'édition
        }
        return null;
    }
}