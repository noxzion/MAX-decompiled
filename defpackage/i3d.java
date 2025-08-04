package defpackage;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes2.dex */
public final class i3d {
    public final Context a;
    public volatile boolean d;
    public c9e f;
    public c9e h;
    public volatile d3d k;
    public volatile d3d l;
    public final Object b = new Object();
    public final v2b c = new v2b(new ke(7, this));
    public final long e = System.currentTimeMillis();
    public long g = Long.MIN_VALUE;
    public long i = Long.MIN_VALUE;
    public List j = hw4.a;

    public i3d(Context context) {
        this.a = context;
    }

    public static void d(i3d i3dVar, int i, boolean z, z9d z9dVar, int i2) {
        d3d d3dVar = null;
        if ((i2 & 1) != 0) {
            d3d d3dVar2 = i3dVar.k;
            if (d3dVar2 == null) {
                d3dVar2 = null;
            }
            i = d3dVar2.f;
        }
        if ((i2 & 2) != 0) {
            d3d d3dVar3 = i3dVar.k;
            if (d3dVar3 == null) {
                d3dVar3 = null;
            }
            z = d3dVar3.h;
        }
        if ((i2 & 4) != 0) {
            d3d d3dVar4 = i3dVar.k;
            if (d3dVar4 == null) {
                d3dVar4 = null;
            }
            z9dVar = d3dVar4.g;
        }
        synchronized (i3dVar.b) {
            i3dVar.b();
            d3d d3dVar5 = i3dVar.k;
            if (d3dVar5 == null) {
                d3dVar5 = null;
            }
            i3dVar.k = d3d.a(d3dVar5, i, z9dVar, z, 31);
            List listS = o23.S(1, i3dVar.j);
            d3d d3dVar6 = i3dVar.k;
            if (d3dVar6 != null) {
                d3dVar = d3dVar6;
            }
            ArrayList arrayListJ0 = o23.j0(listS, d3dVar);
            i3dVar.j = arrayListJ0;
            i3dVar.c.p(js.F(arrayListJ0).toString(), "session_states");
            i3dVar.c.s();
        }
    }

    public final void a() {
        synchronized (this.b) {
            b();
            this.i = this.e;
            this.j = Collections.singletonList(o23.e0(this.j));
            this.c.p(Long.valueOf(this.i), "session_state_upload_ts");
            this.c.p(js.F(this.j).toString(), "session_states");
            this.c.s();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0063 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0029, B:14:0x0032, B:19:0x0057, B:21:0x0063, B:24:0x0069, B:25:0x007a, B:27:0x0098, B:28:0x009c, B:31:0x00bd, B:32:0x00c1, B:35:0x00c6, B:37:0x0100, B:39:0x010c, B:43:0x0123, B:18:0x0053), top: B:51:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0029, B:14:0x0032, B:19:0x0057, B:21:0x0063, B:24:0x0069, B:25:0x007a, B:27:0x0098, B:28:0x009c, B:31:0x00bd, B:32:0x00c1, B:35:0x00c6, B:37:0x0100, B:39:0x010c, B:43:0x0123, B:18:0x0053), top: B:51:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0029, B:14:0x0032, B:19:0x0057, B:21:0x0063, B:24:0x0069, B:25:0x007a, B:27:0x0098, B:28:0x009c, B:31:0x00bd, B:32:0x00c1, B:35:0x00c6, B:37:0x0100, B:39:0x010c, B:43:0x0123, B:18:0x0053), top: B:51:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0100 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0029, B:14:0x0032, B:19:0x0057, B:21:0x0063, B:24:0x0069, B:25:0x007a, B:27:0x0098, B:28:0x009c, B:31:0x00bd, B:32:0x00c1, B:35:0x00c6, B:37:0x0100, B:39:0x010c, B:43:0x0123, B:18:0x0053), top: B:51:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i3d.b():void");
    }

    public final c9e c() {
        Map mapSingletonMap;
        b();
        c9e c9eVar = this.f;
        if (c9eVar == null) {
            c9eVar = null;
        }
        c9eVar.getClass();
        String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.US).format(new Date());
        Map map = c9eVar.m;
        if (map.isEmpty()) {
            mapSingletonMap = Collections.singletonMap("date", str);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put("date", str);
            mapSingletonMap = linkedHashMap;
        }
        return c9e.a(c9eVar, false, mapSingletonMap, 12287);
    }

    public final void e(boolean z) {
        synchronized (this.b) {
            b();
            c9e c9eVar = this.f;
            if ((c9eVar == null ? null : c9eVar).k == z) {
                return;
            }
            if (c9eVar == null) {
                c9eVar = null;
            }
            c9e c9eVarA = c9e.a(c9eVar, z, null, 15359);
            this.f = c9eVarA;
            this.c.p(xs7.S(c9eVarA).toString(), "session_system_state");
            d(this, 0, z, null, 5);
        }
    }

    public final void f(Map map) {
        boolean z;
        synchronized (this.b) {
            try {
                b();
                c9e c9eVar = this.f;
                c9e c9eVar2 = null;
                if (c9eVar == null) {
                    c9eVar = null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(c9eVar.m);
                loop0: while (true) {
                    z = false;
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        String str2 = (String) entry.getValue();
                        String strY0 = h0e.y0(32, str);
                        String strY02 = str2 != null ? h0e.y0(64, str2) : null;
                        if (hhd.f(linkedHashMap.get(strY0), strY02)) {
                            break;
                        }
                        if (strY02 != null) {
                            linkedHashMap.put(strY0, strY02);
                        } else {
                            linkedHashMap.remove(strY0);
                        }
                        z = true;
                    }
                }
                if (z) {
                    c9e c9eVar3 = this.f;
                    if (c9eVar3 != null) {
                        c9eVar2 = c9eVar3;
                    }
                    c9e c9eVarA = c9e.a(c9eVar2, false, linkedHashMap, 12287);
                    this.f = c9eVarA;
                    this.c.p(xs7.S(c9eVarA).toString(), "session_system_state");
                    this.c.s();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(int i) {
        b();
        d3d d3dVar = this.l;
        if (d3dVar != null) {
            synchronized (this.b) {
                b();
                d3d d3dVarA = d3d.a(d3dVar, i, null, false, 223);
                this.l = d3dVarA;
                if (this.j.size() <= 1) {
                    return;
                }
                ArrayList arrayListJ0 = o23.j0(o23.j0(o23.S(2, this.j), d3dVarA), o23.e0(this.j));
                this.j = arrayListJ0;
                this.c.p(js.F(arrayListJ0).toString(), "session_states");
                this.c.s();
            }
        }
    }
}
