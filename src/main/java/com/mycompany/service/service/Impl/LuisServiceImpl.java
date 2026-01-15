package com.mycompany.service.service.Impl;


import com.mycompany.service.model.Department;
import com.mycompany.service.model.Employee;
import com.mycompany.service.model.Manager;
import com.mycompany.service.service.LuisService;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Service;
import util.HibernateUtil;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class LuisServiceImpl implements LuisService {
    @Override
    public void oneMany() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        session.beginTransaction();

        Department department = new Department();

        department.setName("luis acevedo");
        session.save(department);

        Manager managers = new Manager();
        managers.setName("Juan perez");

        managers.setDepartment(department);
        department.getManagers().add(managers);

        session.save(managers);

        session.getTransaction().commit();
        System.out.println("Done");

    }

    @Override
    public List<Employee> criteriaSearch(long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        List<Employee> result=new ArrayList<Employee>();
        try {
            tx = session.beginTransaction();
            Criteria employeeCriteria = session.createCriteria(Employee.class);

            employeeCriteria.add(Restrictions.eq("id",id));

            List employeeList = employeeCriteria.list();
            for (Iterator iterator  = employeeList.iterator();iterator.hasNext();) {
                Employee employee= (Employee)iterator.next();
                result.add(employee);

            }
            tx.commit();
        }
        catch (HibernateException e) {
            if (tx != null)
                tx.rollback();
            e.printStackTrace();
        }
        finally {
            session.close();
        }

        return result;

    }

    @Override
    public List<Employee> criteriaAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        List<Employee> result=new ArrayList<Employee>();
        try {
            tx = session.beginTransaction();
            Criteria employeeCriteria = session.createCriteria(Employee.class);

            List employeeList = employeeCriteria.list();
            for (Iterator iterator  = employeeList.iterator();iterator.hasNext();) {
                Employee employee= (Employee)iterator.next();
                result.add(employee);

            }
            tx.commit();
        }
        catch (HibernateException e) {
            if (tx != null)
                tx.rollback();
            e.printStackTrace();
        }
        finally {
            session.close();
        }

        return result;
    }

    @Override
    public void createEmployee(Employee employee) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.save(employee);
        session.getTransaction().commit();
    }
}