package es.caib.loginib.frontend.procesos;

import javax.annotation.Resource;
import javax.servlet.ServletContext;

import es.caib.loginib.core.api.service.SystemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * Proceso que arranca proceso purga.
 */
@Service
public final class PurgaProcess {

    /** Servlet context. */
    @Autowired
    private ServletContext servletContext;

    /** System service. */
    @Autowired
    private SystemService systemService;

    /** Tarea asincrona. */
    @Resource(name = "purgaAsyncTask")
    private AsyncTaskIntf purgaAsyncTask;

    /** Process. */
    @Scheduled(cron = "${procesos.purga.cron}")
    public void process() {
        if (UtilProcess.checkMaestro("purga", servletContext, systemService)) {
            purgaAsyncTask.doTask();
        }
    }

}
