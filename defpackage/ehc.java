package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public final class ehc {
    public final String a;
    public final xwb b;
    public final AtomicLong c = new AtomicLong(1);
    public final ConcurrentHashMap d = new ConcurrentHashMap();

    public ehc(xwb xwbVar) {
        if (xwbVar == null) {
            throw new IllegalArgumentException("Illegal 'logger' value: null");
        }
        this.a = "RtcCommands";
        this.b = xwbVar;
    }
}
