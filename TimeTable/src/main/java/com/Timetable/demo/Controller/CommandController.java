package com.Timetable.demo.Controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Timetable.demo.Model.Activity;
import com.Timetable.demo.Model.Availability;
import com.Timetable.demo.Model.Block;
import com.Timetable.demo.Model.Classgroup;
import com.Timetable.demo.Model.Classroom;
import com.Timetable.demo.Model.Classyear;
import com.Timetable.demo.Model.Subject;
import com.Timetable.demo.Model.Teacher;
import com.Timetable.demo.Model.Time;
import com.Timetable.demo.Repository.ActivityRepository;
import com.Timetable.demo.Repository.AvailabilityRepository;
import com.Timetable.demo.Repository.BlockRepository;
import com.Timetable.demo.Repository.ClassgroupsRepository;
import com.Timetable.demo.Repository.ClassroomRepository;
import com.Timetable.demo.Repository.ClassyearRepository;
import com.Timetable.demo.Repository.DepartmentRepository;
import com.Timetable.demo.Repository.DiplomaRepository;
import com.Timetable.demo.Repository.SubjectRepository;
import com.Timetable.demo.Repository.TeacherRepository;
import com.Timetable.demo.Repository.TimeRepository;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class CommandController {
	
	@Autowired
    private TeacherRepository teacherRepository;
	@Autowired
    private SubjectRepository subjectRepository;
	
	@Autowired
    private ClassyearRepository classyearRepository;
	@Autowired
    private DepartmentRepository departmentRepository;
	@Autowired
    private DiplomaRepository diplomaRepository;
	@Autowired
    private ClassgroupsRepository classgroupsRepository;
	@Autowired
    private ActivityRepository activityRepository;
	@Autowired
    private BlockRepository blockRepository;
	@Autowired
    private ClassroomRepository classroomRepository;
	@Autowired
    private AvailabilityRepository availabilityRepository;
	@Autowired
    private TimeRepository timeRepository;

	@PostMapping("/runcmd")
    public String runCommand() {
        String command = "fet-cl --inputfile=data1.fet --outputdir=C:\\Users\\User\\Desktop\\Project du emploi du temps\\FrontEnd\\src\\assets --timelimitseconds=15";
     
        StringBuilder output = new StringBuilder();
       try {
            // Set working directory
            File directory = new File("C:\\Users\\User\\Desktop\\Project du emploi du temps\\fet-6.18.1");
          
            // Execute command within the specified directory
            Process process = new ProcessBuilder()
                    .command("cmd", "/c", command)
                    .directory(directory)
                    .start();

            // Read output
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }

            // Wait for the process to complete
            int exitCode = process.waitFor();
            if (exitCode == 0) {
                return "Command executed successfully.\nOutput: " + output.toString();
            } else {
                return "Error executing command. Exit code: " + exitCode;
            }

        } catch (IOException | InterruptedException e) {
            return "Exception occurred: " + e.getMessage();
        }
    }
    @PostMapping("/clearfile")
    public String clearFile() {
        String filePath = "C:\\Users\\User\\Desktop\\Project du emploi du temps\\fet-6.18.1\\data1.fet";

        try (FileWriter fileWriter = new FileWriter(filePath, false)) {
            fileWriter.write("");
            return "File cleared successfully.";
        } catch (IOException e) {
            return "Exception occurred while clearing the file: " + e.getMessage();
        }
    }
    
    @PostMapping("/writeTeachers")
    public String writeTeachersToFile() {
        String filePath = "C:\\Users\\User\\Desktop\\Project du emploi du temps\\fet-6.18.1\\data1.fet";

        // Fetch all data
        List<Teacher> teachers = teacherRepository.findAll();
        List<Subject> subjects = subjectRepository.findAll();
        List<Classyear> classyears = classyearRepository.findAll();
        List<Block> blocks = blockRepository.findAll();
        List<Classroom> classrooms = classroomRepository.findAll();
        List<Activity> activities = activityRepository.findAll();
        List<Availability> availabilities = availabilityRepository.findAll();
        List<Time> times = timeRepository.findAll();

        // Clear the file and write the XML header and initial structure
        try (FileWriter fileWriter = new FileWriter(filePath, false)) {
            fileWriter.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
            fileWriter.write("<fet version=\"6.18.1\">\n");
            fileWriter.write("    <Mode>Official</Mode>\n");
            fileWriter.write("    <Institution_Name>IIT</Institution_Name>\n");
            fileWriter.write("    <Comments>Default comments</Comments>\n");
            fileWriter.write("    <Days_List>\n");
            fileWriter.write("        <Number_of_Days>6</Number_of_Days>\n");
            fileWriter.write("        <Day>\n");
            fileWriter.write("            <Name>Monday</Name>\n");
            fileWriter.write("        </Day>\n");
            fileWriter.write("        <Day>\n");
            fileWriter.write("            <Name>Tuesday</Name>\n");
            fileWriter.write("        </Day>\n");
            fileWriter.write("        <Day>\n");
            fileWriter.write("            <Name>Wednesday</Name>\n");
            fileWriter.write("        </Day>\n");
            fileWriter.write("        <Day>\n");
            fileWriter.write("            <Name>Thursday</Name>\n");
            fileWriter.write("        </Day>\n");
            fileWriter.write("        <Day>\n");
            fileWriter.write("            <Name>Friday</Name>\n");
            fileWriter.write("        </Day>\n");
            fileWriter.write("        <Day>\n");
            fileWriter.write("            <Name>Saturday</Name>\n");
            fileWriter.write("        </Day>\n");
            fileWriter.write("    </Days_List>\n");

            if (!times.isEmpty()) {
                fileWriter.write("    <Hours_List>\n");

                // We assume there is only one Time object. Modify this if there are multiple.
                Time selectedTime = times.get(0); 
                List<String> timeslots = selectedTime.getTimeslots();
                fileWriter.write("        <Number_of_Hours>" + timeslots.size() + "</Number_of_Hours>\n");
                for (String timeslot : timeslots) {
                    fileWriter.write("        <Hour>\n");
                    fileWriter.write("            <Name>" + timeslot + "</Name>\n");
                    fileWriter.write("        </Hour>\n");
                }
                fileWriter.write("    </Hours_List>\n");
            }
        } catch (IOException e) {
            return "Exception occurred while writing the initial structure to the file: " + e.getMessage();
        }

        // Append subjects, teachers, class years, activities, buildings, and rooms in XML format
        try (FileWriter fileWriter = new FileWriter(filePath, true)) {
            // Append subjects
            fileWriter.write("    <Subjects_List>\n");
            for (Subject subject : subjects) {
                fileWriter.write("        <Subject>\n");
                fileWriter.write("            <Name>" + subject.getSubjectName() + "</Name>\n");
                fileWriter.write("            <Comments></Comments>\n");
                fileWriter.write("        </Subject>\n");
            }
            fileWriter.write("    </Subjects_List>\n");

            // Append teachers
            fileWriter.write("    <Teachers_List>\n");
            for (Teacher teacher : teachers) {
                fileWriter.write("        <Teacher>\n");
                fileWriter.write("            <Name>" + teacher.getFirstName()+" "+teacher.getLastName() + "</Name>\n");
                fileWriter.write("            <Target_Number_of_Hours>0</Target_Number_of_Hours>\n");
                fileWriter.write("            <Qualified_Subjects>\n");
                fileWriter.write("            </Qualified_Subjects>\n");
                fileWriter.write("            <Comments></Comments>\n");
                fileWriter.write("        </Teacher>\n");
            }
            fileWriter.write("    </Teachers_List>\n");

            // Append class years, their groups (diplomas), and class groups
            fileWriter.write("    <Students_List>\n");
            for (Classyear classyear : classyears) {
                fileWriter.write("        <Year>\n");
                fileWriter.write("            <Name>" + classyear.getClassyearname() + "</Name>\n");
                fileWriter.write("            <Number_of_Students>0</Number_of_Students>\n");
                fileWriter.write("            <Comments></Comments>\n");

                // Fetch class groups associated with this class year
                List<Classgroup> classgroups = classgroupsRepository.findByClassyearId(classyear.getId());

                for (Classgroup classgroup : classgroups) {
                    // Concatenate diploma name, diploma type, department name, and group name
                    String groupNameWithDiplomaInfo = classyear.getClassyearname() + " " +
                           
                            classgroup.getGroupname();

                    fileWriter.write("            <Group>\n");
                    fileWriter.write("                <Name>" + groupNameWithDiplomaInfo + "</Name>\n");
                    fileWriter.write("                <Number_of_Students>0</Number_of_Students>\n");
                    fileWriter.write("                <Comments></Comments>\n");
                    fileWriter.write("            </Group>\n");
                }

                fileWriter.write("        </Year>\n");
            }
            fileWriter.write("    </Students_List>\n");

            // Append activities
            fileWriter.write("    <Activities_List>\n");
            for (Activity activity : activities) {
                fileWriter.write("        <Activity>\n");
                fileWriter.write("            <Teacher>" + activity.getTeacher().getFirstName()+" "+activity.getTeacher().getLastName() + "</Teacher>\n");
                fileWriter.write("            <Subject>" + activity.getSubject().getSubjectName() + "</Subject>\n");

                // Fetch class groups associated with this activity
                Classgroup classgroup = activity.getClassgroup();
                fileWriter.write("            <Students>" + classgroup.getClassyear().getClassyearname() + " " +
                        
                        classgroup.getGroupname() + "</Students>\n");

                fileWriter.write("            <Duration>" + activity.getDuration() + "</Duration>\n");
                fileWriter.write("            <Total_Duration>" + activity.getDuration() + "</Total_Duration>\n");
                fileWriter.write("            <Id>" + activity.getId() + "</Id>\n");
                fileWriter.write("            <Activity_Group_Id>0</Activity_Group_Id>\n");
                fileWriter.write("            <Active>true</Active>\n");
                fileWriter.write("            <Comments></Comments>\n");
                fileWriter.write("        </Activity>\n");
            }
            fileWriter.write("    </Activities_List>\n");

            // Append blocks
            fileWriter.write("    <Buildings_List>\n");
            for (Block block : blocks) {
                fileWriter.write("        <Building>\n");
                fileWriter.write("            <Name>" + block.getBlockname() + "</Name>\n");
                fileWriter.write("            <Comments></Comments>\n");
                fileWriter.write("        </Building>\n");
            }
            fileWriter.write("    </Buildings_List>\n");

            // Append classrooms
            fileWriter.write("    <Rooms_List>\n");
            for (Classroom classroom : classrooms) {
                fileWriter.write("        <Room>\n");
                fileWriter.write("            <Name>" + classroom.getClassname() + "</Name>\n");
                fileWriter.write("            <Building>" + classroom.getBlock().getBlockname() + "</Building>\n");
                fileWriter.write("            <Capacity>0</Capacity>\n");
                fileWriter.write("            <Comments></Comments>\n");
                fileWriter.write("        </Room>\n");
            }
            fileWriter.write("    </Rooms_List>\n");

            // Add Time Constraints List
            fileWriter.write("    <Time_Constraints_List>\n");
            fileWriter.write("        <ConstraintBasicCompulsoryTime>\n");
            fileWriter.write("            <Weight_Percentage>100</Weight_Percentage>\n");
            fileWriter.write("           <Active>true</Active>\n");
            fileWriter.write("            <Comments></Comments>\n");
            fileWriter.write("        </ConstraintBasicCompulsoryTime>\n");
            fileWriter.write("        <ConstraintBreakTimes>\n");
            
            

            // Add Break Time constraints for each day
            if (!times.isEmpty()) {
                Time selectedTime = times.get(0); // Assume single Time object for simplicity
                List<String> breakSlots = selectedTime.getBreakslots();
                List<String> days = Arrays.asList("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday");
                fileWriter.write("            <Weight_Percentage>100</Weight_Percentage>\n");
                fileWriter.write("        <Number_of_Break_Times>" + breakSlots.size()*6 + "</Number_of_Break_Times>\n");
                for (String day : days) {
                    for (String slot : breakSlots) {
                        fileWriter.write("        <Break_Time>\n");
                        
                        fileWriter.write("            <Day>" + day + "</Day>\n");
                        fileWriter.write("            <Hour>" + slot + "</Hour>\n");
                      
                        fileWriter.write("        </Break_Time>\n");
                    }
                }
            }
            fileWriter.write("    </ConstraintBreakTimes>\n");
            
            for (Availability availability : availabilities) {
                fileWriter.write("        <ConstraintTeacherNotAvailableTimes>\n");
                fileWriter.write("            <Weight_Percentage>100</Weight_Percentage>\n");
                fileWriter.write("            <Teacher>" + availability.getTeacher().getFirstName()+" "+ availability.getTeacher().getLastName() + "</Teacher>\n");
                
                // Get the total number of not available times
                int totalNotAvailableTimes = 0;
                for (List<String> hours : availability.getAvailabilityMap().values()) {
                    totalNotAvailableTimes += hours.size();
                }
                
                fileWriter.write("            <Number_of_Not_Available_Times>" + totalNotAvailableTimes + "</Number_of_Not_Available_Times>\n");
                
                // Iterate over the map to get day and hour
                for (Map.Entry<String, List<String>> entry : availability.getAvailabilityMap().entrySet()) {
                    String day = entry.getKey();
                    List<String> hours = entry.getValue();

                    for (String hour : hours) {
                        fileWriter.write("            <Not_Available_Time>\n");
                        fileWriter.write("                <Day>" + day + "</Day>\n");
                        fileWriter.write("                <Hour>" + hour + "</Hour>\n");
                        fileWriter.write("            </Not_Available_Time>\n");
                    }
                }

                fileWriter.write("            <Comments></Comments>\n");
                fileWriter.write("        </ConstraintTeacherNotAvailableTimes>\n");
            }

            fileWriter.write("    </Time_Constraints_List>\n");
            fileWriter.write("    <Space_Constraints_List>\n");
            fileWriter.write("        <ConstraintBasicCompulsorySpace>\n");
            fileWriter.write("            <Weight_Percentage>100</Weight_Percentage>\n");
            fileWriter.write("            <Active>true</Active>\n");
            fileWriter.write("            <Comments></Comments>\n");
            fileWriter.write("        </ConstraintBasicCompulsorySpace>\n");
            
            for (Subject subject : subjects) {
                List<Classroom> subjectClassrooms = classroomRepository.findBySubjectId(subject.getId());
                if (subjectClassrooms.size() == 1) {
                    // Single preferred room
                    fileWriter.write("    <ConstraintSubjectPreferredRoom>\n");
                    fileWriter.write("        <Weight_Percentage>100</Weight_Percentage>\n");
                    fileWriter.write("        <Subject>" + subject.getSubjectName() + "</Subject>\n");
                    fileWriter.write("        <Room>" + subjectClassrooms.get(0).getClassname() + "</Room>\n");
                    fileWriter.write("        <Active>true</Active>\n");
                    fileWriter.write("        <Comments></Comments>\n");
                    fileWriter.write("    </ConstraintSubjectPreferredRoom>\n");
                } else if (subjectClassrooms.size() > 1) {
                    // Multiple preferred rooms
                    fileWriter.write("    <ConstraintSubjectPreferredRooms>\n");
                    fileWriter.write("        <Weight_Percentage>100</Weight_Percentage>\n");
                    fileWriter.write("        <Subject>" + subject.getSubjectName() + "</Subject>\n");
                    fileWriter.write("        <Number_of_Preferred_Rooms>" + subjectClassrooms.size() + "</Number_of_Preferred_Rooms>\n");
                    for (Classroom classroom : subjectClassrooms) {
                        fileWriter.write("        <Preferred_Room>" + classroom.getClassname() + "</Preferred_Room>\n");
                    }
                    fileWriter.write("        <Active>true</Active>\n");
                    fileWriter.write("        <Comments></Comments>\n");
                    fileWriter.write("    </ConstraintSubjectPreferredRooms>\n");
                }
            }
            fileWriter.write("    </Space_Constraints_List>\n");
            
            
            


            // Closing tag for the root element
            fileWriter.write("</fet>\n");

        } catch (IOException e) {
            return "Exception occurred while writing to the file: " + e.getMessage();
        }

        return "Data successfully written to " + filePath;
    }








    
    
}
