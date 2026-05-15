package com.projects.staff_project;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class staffFileService {

    private static final String FILE_PATH =
            "src/main/resources/data/staff.txt";

    // READ DATA
    public static List<Staff> readStaff() {

        List<Staff> list = new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(new FileReader(FILE_PATH));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                Staff staff = new Staff(

                        data[0],
                        data[1],
                        data[2],
                        Double.parseDouble(data[3])
                );

                list.add(staff);
            }

            br.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    // WRITE DATA
    public static void saveStaff(List<Staff> staffList) {

        try {

            BufferedWriter bw =
                    new BufferedWriter(new FileWriter(FILE_PATH));

            for (Staff staff : staffList) {

                bw.write(

                        staff.getId() + "," +
                                staff.getStaffName() + "," +
                                staff.getStaffTitle() + "," +
                                staff.getStaffSalary()
                );

                bw.newLine();
            }

            bw.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}