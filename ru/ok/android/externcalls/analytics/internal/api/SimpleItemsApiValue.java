package ru.ok.android.externcalls.analytics.internal.api;

import defpackage.oq0;
import defpackage.t67;
import java.io.IOException;
import java.util.Iterator;
import ru.ok.android.api.json.JsonSerializeException;
import ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent;
import ru.ok.android.externcalls.analytics.internal.event.EventSerializer;

/* loaded from: classes2.dex */
public class SimpleItemsApiValue extends oq0 {
    private final Iterable<CallAnalyticsEvent> items;

    public SimpleItemsApiValue(Iterable<CallAnalyticsEvent> iterable) {
        this.items = iterable;
    }

    @Override // defpackage.oq0
    public void write(t67 t67Var) throws JsonSerializeException, IOException {
        t67Var.u();
        Iterator<CallAnalyticsEvent> it = this.items.iterator();
        while (it.hasNext()) {
            EventSerializer.INSTANCE.serialize(t67Var, it.next());
        }
        t67Var.t();
    }
}
