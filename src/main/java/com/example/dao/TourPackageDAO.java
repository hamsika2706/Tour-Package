package com.example.dao;

import com.example.model.TourPackage;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class TourPackageDAO {

    public List<TourPackage> listAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from TourPackage", TourPackage.class).list();
        }
    }

    public TourPackage findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(TourPackage.class, id);
        }
    }

    public void save(TourPackage tp) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(tp);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void update(TourPackage tp) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(tp);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void delete(Long id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            TourPackage tp = session.get(TourPackage.class, id);
            if (tp != null) session.remove(tp);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public List<TourPackage> filter(String location, String theme, Integer minDuration, Integer maxDuration) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "from TourPackage where 1=1";
            if (location != null && !location.isEmpty()) hql += " and location = :location";
            if (theme != null && !theme.isEmpty()) hql += " and theme = :theme";
            if (minDuration != null) hql += " and durationDays >= :minD";
            if (maxDuration != null) hql += " and durationDays <= :maxD";
            Query<TourPackage> q = session.createQuery(hql, TourPackage.class);
            if (location != null && !location.isEmpty()) q.setParameter("location", location);
            if (theme != null && !theme.isEmpty()) q.setParameter("theme", theme);
            if (minDuration != null) q.setParameter("minD", minDuration);
            if (maxDuration != null) q.setParameter("maxD", maxDuration);
            return q.list();
        }
    }
}
