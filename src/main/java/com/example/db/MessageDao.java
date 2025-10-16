package com.example.db;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.UUID;

public class MessageDao {
    private final SessionFactory sf;

    public MessageDao(SessionFactory sf) {
        this.sf = sf;
    }

    public void save(UUID uuid, String text) {
        if (text != null && text.length() > 256) text = text.substring(0, 256);
        Transaction tx = null;
        try (Session session = sf.openSession()) {
            tx = session.beginTransaction();
            session.persist(new MessageEntity(uuid, text));
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}
