package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ru.ok.android.externcalls.analytics.CallAnalyticsSender;
import ru.ok.android.externcalls.analytics.events.EventItemValue;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.externcalls.analytics.events.SdkMetricStatEvent;

/* loaded from: classes2.dex */
public final class x41 implements w41 {
    public static final List e = Collections.singletonList("rtt");
    public final CallAnalyticsSender a;
    public final eje b;
    public EventItemsMap c;
    public final ArrayList d = new ArrayList();

    public x41(CallAnalyticsSender callAnalyticsSender, fje fjeVar) {
        this.a = callAnalyticsSender;
        this.b = fjeVar;
    }

    public final void b(swf swfVar, EventItemsMap eventItemsMap) {
        long jLongValue;
        EventItemsMap eventItemsMap2 = swfVar.c;
        eventItemsMap2.addAll(eventItemsMap);
        Long l = swfVar.d;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            eje ejeVar = this.b;
            Long lA = ((fje) ejeVar).a();
            if (lA != null) {
                l = lA;
                jLongValue = l.longValue();
            } else {
                ((fje) ejeVar).getClass();
                jLongValue = System.currentTimeMillis();
            }
        }
        this.a.send(new SdkMetricStatEvent.Builder(swfVar.a, swfVar.b).addAll(eventItemsMap2.getItems()).set("timestamp", Long.valueOf(jLongValue)).build());
    }

    public final void c(String str, EventItemValue eventItemValue, EventItemsMap eventItemsMap) {
        swf swfVar = new swf(str, eventItemValue, eventItemsMap, ((fje) this.b).a());
        EventItemsMap eventItemsMap2 = this.c;
        if (eventItemsMap2 == null) {
            this.d.add(swfVar);
        } else {
            b(swfVar, eventItemsMap2);
        }
    }
}
