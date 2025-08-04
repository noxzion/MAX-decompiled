package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class vn6 {
    public static final Pattern i = Pattern.compile(".*typ (host|prflx|srflx|relay+).*");
    public static final Pattern j = Pattern.compile(".*transport=(tcp|udp).*");
    public static final Pattern k = Pattern.compile(".*(?:tcp|udp) \\d+ (\\S+).*");
    public final axb a;
    public final xwb b;
    public final int c;
    public long e;
    public long f;
    public String h;
    public boolean g = false;
    public final HashMap d = new HashMap();

    public vn6(axb axbVar, xwb xwbVar, int i2) {
        this.a = axbVar;
        this.b = xwbVar;
        this.c = i2;
        for (xxf xxfVar : xxf.values()) {
            this.d.put(xxfVar, 0);
        }
    }

    public final void a(boolean z) {
        if (this.f == 0 || this.g) {
            return;
        }
        this.g = true;
        HashMap map = new HashMap();
        String str = this.h;
        if (str == null) {
            this.h = null;
            int i2 = this.c;
            if (i2 == 0) {
                this.h = "direct";
            } else if (i2 == 1) {
                this.h = "server_send";
            } else if (i2 == 2) {
                this.h = "server_recv";
            }
            str = this.h;
        }
        if (str == null) {
            this.b.log("CandidateLog", "unknown topology, not logging connect");
        }
        StringBuilder sbN = me4.n(str, ":");
        sbN.append(z ? SystemClock.elapsedRealtime() - this.f : -1L);
        map.put("param", sbN.toString());
        this.a.log(axb.COLLECTOR_VIDEO, "callCandidatesApply", map);
    }
}
