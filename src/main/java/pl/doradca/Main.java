package pl.doradca;

import org.kie.api.io.ResourceType;
import org.kie.api.runtime.KieSession;
import org.kie.internal.io.ResourceFactory;
import org.kie.internal.utils.KieHelper;

public class Main {

    public static void main(String[] args) {
        KieSession sesja = new KieHelper()
                .addResource(ResourceFactory.newClassPathResource("doradca.drl", "UTF-8"), ResourceType.DRL)
                .build()
                .newKieSession();

        sesja.setGlobal("ui", new OknoSwing());
        sesja.fireAllRules();
        sesja.dispose();
    }
}
