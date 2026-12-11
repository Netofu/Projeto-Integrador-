package br.com.arthub.dao;

import br.com.arthub.model.Report;
import br.com.arthub.model.StatusReport;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class ReportDAO extends GenericDAO<Report, Long> {

    @Override
    protected Class<Report> getEntityClass() { return Report.class; }

    public List<Report> listarPorAutor(Long autorId) {
        return em.createQuery(
                "SELECT r FROM Report r WHERE r.autor.id = :id ORDER BY r.dataReporte DESC",
                Report.class)
                .setParameter("id", autorId)
                .getResultList();
    }

    public List<Report> listarPorReportado(Long reportadoId) {
        return em.createQuery(
                "SELECT r FROM Report r WHERE r.reportado.id = :id ORDER BY r.dataReporte DESC",
                Report.class)
                .setParameter("id", reportadoId)
                .getResultList();
    }

    public List<Report> listarPorStatus(StatusReport status) {
        return em.createQuery(
                "SELECT r FROM Report r WHERE r.status = :st", Report.class)
                .setParameter("st", status)
                .getResultList();
    }

    public List<Report> listarAbertos() {
        return em.createQuery(
                "SELECT r FROM Report r WHERE r.status = :st ORDER BY r.dataReporte ASC",
                Report.class)
                .setParameter("st", StatusReport.ABERTO)
                .getResultList();
    }

    public long contarReportsAtivosContra(Long usuarioId) {
        return em.createQuery(
                "SELECT COUNT(r) FROM Report r WHERE r.reportado.id = :id " +
                "AND r.status IN ('ABERTO','EM_ANALISE')", Long.class)
                .setParameter("id", usuarioId)
                .getSingleResult();
    }
}