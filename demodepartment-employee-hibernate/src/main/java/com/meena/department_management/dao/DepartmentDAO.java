package com.meena.department_management.dao;

import com.meena.department_management.entity.Department;
import com.meena.department_management.entity.Employee;
import com.meena.department_management.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class DepartmentDAO {

    // Create Department
    public void saveDepartment(Department department) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.persist(department);

            transaction.commit();

            System.out.println("Department Saved Successfully");

        } catch (Exception e) {

            if (transaction != null)
                transaction.rollback();

            System.out.println(e.getMessage());
        }
    }

    // Get Department By ID
    public Department getDepartmentById(Long id) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.get(Department.class, id);
        }
    }

    // Get All Departments
    public List<Department> getAllDepartments() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery("from Department", Department.class).list();
        }
    }

    // Update Department
    public void updateDepartment(Department department) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.merge(department);

            transaction.commit();

            System.out.println("Department Updated Successfully");

        } catch (Exception e) {

            if (transaction != null)
                transaction.rollback();

            System.out.println(e.getMessage());
        }
    }

    // Delete Department
    public void deleteDepartment(Long id) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Department department = session.get(Department.class, id);

            if (department != null) {

                session.remove(department);

                System.out.println("Department Deleted Successfully");

            } else {

                System.out.println("Department Not Found");
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null)
                transaction.rollback();

            System.out.println(e.getMessage());
        }
    }

    // Transfer Employee
    public void transferEmployee(Employee employee, Department newDepartment) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            employee.setDepartment(newDepartment);

            session.merge(employee);

            transaction.commit();

            System.out.println("Employee Transferred Successfully");

        } catch (Exception e) {

            if (transaction != null)
                transaction.rollback();

            System.out.println(e.getMessage());
        }
    }
}