package com.school.backend.config;

import com.school.backend.entity.*;
import com.school.backend.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final SchoolClassRepository classRepository;
    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final BookRepository bookRepository;
    private final NoticeRepository noticeRepository;
    private final SchoolSettingsRepository settingsRepository;

    public DataLoader(SchoolClassRepository classRepository,
                      TeacherRepository teacherRepository,
                      StudentRepository studentRepository,
                      SubjectRepository subjectRepository,
                      BookRepository bookRepository,
                      NoticeRepository noticeRepository,
                      SchoolSettingsRepository settingsRepository) {
        this.classRepository = classRepository;
        this.teacherRepository = teacherRepository;
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
        this.bookRepository = bookRepository;
        this.noticeRepository = noticeRepository;
        this.settingsRepository = settingsRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        seedClasses();
        seedTeachers();
        seedStudents();
        seedSubjects();
        seedBooks();
        seedNotices();
        seedSettings();
    }

    private void seedClasses() {
        if (classRepository.count() == 0) {
            SchoolClass c1 = new SchoolClass(null, "10-A", "10", "A", "Sample Teacher One", "Room 101", 40, 2, "active", null);
            SchoolClass c2 = new SchoolClass(null, "10-B", "10", "B", "Sample Teacher Two", "Room 102", 40, 0, "active", null);
            SchoolClass c3 = new SchoolClass(null, "9-A", "9", "A", "Sample Teacher Three", "Room 201", 40, 0, "active", null);
            SchoolClass c4 = new SchoolClass(null, "9-B", "9", "B", "Sample Teacher Four", "Room 202", 40, 0, "active", null);

            classRepository.saveAll(List.of(c1, c2, c3, c4));
        }
    }

    private void seedTeachers() {
        if (teacherRepository.count() == 0) {
            Teacher t1 = new Teacher();
            t1.setName("Sample Teacher One");
            t1.setEmployeeId("T001");
            t1.setEmail("teacher.one@example.com");
            t1.setPhone("0000000000");
            t1.setDepartment("Mathematics");
            t1.setSubject("Mathematics");
            t1.setClasses("10-A, 10-B");
            t1.setStatus("active");
            t1.setSalary(52000.0);

            Teacher t2 = new Teacher();
            t2.setName("Sample Teacher Two");
            t2.setEmployeeId("T002");
            t2.setEmail("teacher.two@example.com");
            t2.setPhone("0000000000");
            t2.setDepartment("Science");
            t2.setSubject("Physics");
            t2.setClasses("10-A, 9-A");
            t2.setStatus("active");
            t2.setSalary(48000.0);

            teacherRepository.saveAll(List.of(t1, t2));
        }
    }

    private void seedStudents() {
        if (studentRepository.count() == 0) {
            Student s1 = new Student();
            s1.setName("Sample Student One");
            s1.setAdmissionNumber("ADM-2026-001");
            s1.setRollNumber("01");
            s1.setClassName("10-A");
            s1.setAcademicYear("2026-2027");
            s1.setGender("Unspecified");
            s1.setParentName("Sample Parent One");
            s1.setRelationship("Parent");
            s1.setParentPhone("0000000000");
            s1.setParentEmail("parent.one@example.com");
            s1.setAddress("Example Address One");
            s1.setCity("Example City");
            s1.setState("Example State");
            s1.setPincode("000000");
            s1.setAttendance("95%");
            s1.setPerformance("A+");
            s1.setStatus("active");

            Student s2 = new Student();
            s2.setName("Sample Student Two");
            s2.setAdmissionNumber("ADM-2026-002");
            s2.setRollNumber("02");
            s2.setClassName("10-A");
            s2.setAcademicYear("2026-2027");
            s2.setGender("Unspecified");
            s2.setParentName("Sample Parent Two");
            s2.setRelationship("Parent");
            s2.setParentPhone("0000000000");
            s2.setParentEmail("parent.two@example.com");
            s2.setAddress("Example Address Two");
            s2.setCity("Example City");
            s2.setState("Example State");
            s2.setPincode("000000");
            s2.setAttendance("92%");
            s2.setPerformance("A");
            s2.setStatus("active");

            studentRepository.saveAll(List.of(s1, s2));
        }
    }

    private void seedSubjects() {
        if (subjectRepository.count() == 0) {
            Subject sub1 = new Subject(null, "Mathematics", "MATH101", "10-A", "Sample Teacher One", "Theory", 100, 33, null);
            Subject sub2 = new Subject(null, "Science", "SCI101", "10-A", "Sample Teacher Two", "Theory & Practical", 100, 33, null);
            Subject sub3 = new Subject(null, "English", "ENG101", "10-A", "Sample Teacher Three", "Theory", 100, 33, null);

            subjectRepository.saveAll(List.of(sub1, sub2, sub3));
        }
    }

    private void seedBooks() {
        if (bookRepository.count() == 0) {
            Book b1 = new Book(null, "Concepts of Modern Physics", "Arthur Beiser", "978-0070151550", "Science", "6th", 10, 8, "Shelf B-2", "Available", null);
            Book b2 = new Book(null, "Higher Algebra", "Hall & Knight", "978-8187421124", "Mathematics", "4th", 8, 7, "Shelf A-1", "Available", null);
            Book b3 = new Book(null, "Introduction to Algorithms", "CLRS", "978-0262033848", "Computer Science", "3rd", 5, 4, "Shelf C-4", "Available", null);

            bookRepository.saveAll(List.of(b1, b2, b3));
        }
    }

    private void seedNotices() {
        if (noticeRepository.count() == 0) {
            Notice n1 = new Notice(null, "Annual Sports Day 2026", "Annual sports day will be celebrated on December 15th. Registrations for track and field events are open.", "Event", "All", "2026-11-20", "2026-12-16", "Principal", "Published", null);
            Notice n2 = new Notice(null, "Mid-Term Examination Schedule", "Mid-term examinations will commence from next Monday. Please review the updated timetable.", "Academic", "Students", "2026-11-18", "2026-12-05", "Examination Committee", "Published", null);

            noticeRepository.saveAll(List.of(n1, n2));
        }
    }

    private void seedSettings() {
        if (settingsRepository.count() == 0) {
            settingsRepository.save(new SchoolSettings());
        }
    }
}
