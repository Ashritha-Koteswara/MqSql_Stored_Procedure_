package org.example;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/Student")
@Produces(MediaType.APPLICATION_JSON)
public class StudentResource {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(StudentResource.class);

    private final StudentService service =
            new StudentService();

    // INSERT
    @POST
    @Path("/insert")
    @Consumes(MediaType.APPLICATION_JSON)
    public Student addStudent(Student student)
            throws Exception {

        LOGGER.info("Adding student with id {}", student.getId());

        service.addStudent(student);

        return student;
    }

    // GET ALL
    @GET
    @Path("/all")
    public List<Student> getAllStudents()
            throws Exception {

        LOGGER.info("Fetching all students");

        return service.getAllStudents();
    }

    // GET BY ID
    @GET
    @Path("/{id}")
    public Student getStudentById(
            @PathParam("id") int id)
            throws Exception {

        LOGGER.info("Searching for student with id {}", id);

        return service.getStudentById(id);
    }

    // UPDATE
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public String updateStudent(
            @PathParam("id") int id,
            Student student)
            throws Exception {

        LOGGER.info("Updating student with id {}", id);

        service.updateStudent(id, student);

        return "Student updated successfully";
    }

    // DELETE
    @DELETE
    @Path("/{id}")
    public String deleteStudent(
            @PathParam("id") int id)
            throws Exception {

        LOGGER.info("Deleting student with id {}", id);

        service.deleteStudent(id);

        return "Student deleted successfully";
    }
}