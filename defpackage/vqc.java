package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.http.HttpStatus;
import org.json.JSONArray;
import org.json.JSONException;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public abstract class vqc extends f3 implements xzc {
    public static final hw4 o;
    public static final r7e p;
    public final bs h;
    public final r7e i;
    public final dbc j;
    public final dbc k;
    public final r7e l;
    public final CopyOnWriteArraySet m;
    public final r7e n;

    static {
        p23.B("TOP", "NEW");
        p23.B("RECENT", "NEW", "TOP");
        o = hw4.a;
        p = new r7e(new vfc(6));
    }

    public vqc(Context context, we5 we5Var) {
        super(context, "settings.prefs", we5Var);
        this.h = new bs(1);
        final int i = 0;
        this.i = new r7e(new s16(this) { // from class: tqc
            public final /* synthetic */ vqc b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        vqc vqcVar = this.b;
                        vqcVar.getClass();
                        return jk0.z(Integer.valueOf((int) vqcVar.o(PmsKey.f24debugmode, 0)));
                    case 1:
                        vqc vqcVar2 = this.b;
                        bs bsVar = xzc.a;
                        try {
                            PmsKey pmsKey = PmsKey.f95reacterrors;
                            vqcVar2.getClass();
                            List listG = vqcVar2.g(pmsKey.name(), null);
                            return listG != null ? new bs((Collection) listG) : bsVar;
                        } catch (Throwable th) {
                            udd.s(vqcVar2.e, "reactErrors parse failure!", th);
                            return bsVar;
                        }
                    case 2:
                        return Boolean.valueOf(this.b.m(PmsKey.f100savedmessagesenabled, false));
                    default:
                        PmsKey pmsKey2 = PmsKey.f120videopreview;
                        vqc vqcVar3 = this.b;
                        String strV = vqcVar3.v(pmsKey2, null);
                        int i2 = 480;
                        int i3 = 270;
                        if (strV == null || strV.length() == 0) {
                            return new wia(480, 270);
                        }
                        try {
                            Matcher matcher = ((Pattern) vqc.p.getValue()).matcher(strV.toUpperCase(Locale.US));
                            if (matcher.find()) {
                                String strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                i2 = Integer.parseInt(strGroup);
                                String strGroup2 = matcher.group(2);
                                if (strGroup2 == null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                i3 = Integer.parseInt(strGroup2);
                            }
                        } catch (Throwable th2) {
                            udd.u(vqcVar3.e, th2, "invalid video preview template %s", strV);
                        }
                        return new wia(Integer.valueOf(i2), Integer.valueOf(i3));
                }
            }
        });
        final int i2 = 1;
        this.j = new dbc(new s16(this) { // from class: tqc
            public final /* synthetic */ vqc b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        vqc vqcVar = this.b;
                        vqcVar.getClass();
                        return jk0.z(Integer.valueOf((int) vqcVar.o(PmsKey.f24debugmode, 0)));
                    case 1:
                        vqc vqcVar2 = this.b;
                        bs bsVar = xzc.a;
                        try {
                            PmsKey pmsKey = PmsKey.f95reacterrors;
                            vqcVar2.getClass();
                            List listG = vqcVar2.g(pmsKey.name(), null);
                            return listG != null ? new bs((Collection) listG) : bsVar;
                        } catch (Throwable th) {
                            udd.s(vqcVar2.e, "reactErrors parse failure!", th);
                            return bsVar;
                        }
                    case 2:
                        return Boolean.valueOf(this.b.m(PmsKey.f100savedmessagesenabled, false));
                    default:
                        PmsKey pmsKey2 = PmsKey.f120videopreview;
                        vqc vqcVar3 = this.b;
                        String strV = vqcVar3.v(pmsKey2, null);
                        int i22 = 480;
                        int i3 = 270;
                        if (strV == null || strV.length() == 0) {
                            return new wia(480, 270);
                        }
                        try {
                            Matcher matcher = ((Pattern) vqc.p.getValue()).matcher(strV.toUpperCase(Locale.US));
                            if (matcher.find()) {
                                String strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                i22 = Integer.parseInt(strGroup);
                                String strGroup2 = matcher.group(2);
                                if (strGroup2 == null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                i3 = Integer.parseInt(strGroup2);
                            }
                        } catch (Throwable th2) {
                            udd.u(vqcVar3.e, th2, "invalid video preview template %s", strV);
                        }
                        return new wia(Integer.valueOf(i22), Integer.valueOf(i3));
                }
            }
        });
        final int i3 = 2;
        this.k = new dbc(new s16(this) { // from class: tqc
            public final /* synthetic */ vqc b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        vqc vqcVar = this.b;
                        vqcVar.getClass();
                        return jk0.z(Integer.valueOf((int) vqcVar.o(PmsKey.f24debugmode, 0)));
                    case 1:
                        vqc vqcVar2 = this.b;
                        bs bsVar = xzc.a;
                        try {
                            PmsKey pmsKey = PmsKey.f95reacterrors;
                            vqcVar2.getClass();
                            List listG = vqcVar2.g(pmsKey.name(), null);
                            return listG != null ? new bs((Collection) listG) : bsVar;
                        } catch (Throwable th) {
                            udd.s(vqcVar2.e, "reactErrors parse failure!", th);
                            return bsVar;
                        }
                    case 2:
                        return Boolean.valueOf(this.b.m(PmsKey.f100savedmessagesenabled, false));
                    default:
                        PmsKey pmsKey2 = PmsKey.f120videopreview;
                        vqc vqcVar3 = this.b;
                        String strV = vqcVar3.v(pmsKey2, null);
                        int i22 = 480;
                        int i32 = 270;
                        if (strV == null || strV.length() == 0) {
                            return new wia(480, 270);
                        }
                        try {
                            Matcher matcher = ((Pattern) vqc.p.getValue()).matcher(strV.toUpperCase(Locale.US));
                            if (matcher.find()) {
                                String strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                i22 = Integer.parseInt(strGroup);
                                String strGroup2 = matcher.group(2);
                                if (strGroup2 == null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                i32 = Integer.parseInt(strGroup2);
                            }
                        } catch (Throwable th2) {
                            udd.u(vqcVar3.e, th2, "invalid video preview template %s", strV);
                        }
                        return new wia(Integer.valueOf(i22), Integer.valueOf(i32));
                }
            }
        });
        this.l = new r7e(new t2a(context, 27));
        this.m = new CopyOnWriteArraySet();
        final int i4 = 3;
        this.n = new r7e(new s16(this) { // from class: tqc
            public final /* synthetic */ vqc b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        vqc vqcVar = this.b;
                        vqcVar.getClass();
                        return jk0.z(Integer.valueOf((int) vqcVar.o(PmsKey.f24debugmode, 0)));
                    case 1:
                        vqc vqcVar2 = this.b;
                        bs bsVar = xzc.a;
                        try {
                            PmsKey pmsKey = PmsKey.f95reacterrors;
                            vqcVar2.getClass();
                            List listG = vqcVar2.g(pmsKey.name(), null);
                            return listG != null ? new bs((Collection) listG) : bsVar;
                        } catch (Throwable th) {
                            udd.s(vqcVar2.e, "reactErrors parse failure!", th);
                            return bsVar;
                        }
                    case 2:
                        return Boolean.valueOf(this.b.m(PmsKey.f100savedmessagesenabled, false));
                    default:
                        PmsKey pmsKey2 = PmsKey.f120videopreview;
                        vqc vqcVar3 = this.b;
                        String strV = vqcVar3.v(pmsKey2, null);
                        int i22 = 480;
                        int i32 = 270;
                        if (strV == null || strV.length() == 0) {
                            return new wia(480, 270);
                        }
                        try {
                            Matcher matcher = ((Pattern) vqc.p.getValue()).matcher(strV.toUpperCase(Locale.US));
                            if (matcher.find()) {
                                String strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                i22 = Integer.parseInt(strGroup);
                                String strGroup2 = matcher.group(2);
                                if (strGroup2 == null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                i32 = Integer.parseInt(strGroup2);
                            }
                        } catch (Throwable th2) {
                            udd.u(vqcVar3.e, th2, "invalid video preview template %s", strV);
                        }
                        return new wia(Integer.valueOf(i22), Integer.valueOf(i32));
                }
            }
        });
    }

    @Override // defpackage.f3
    public final void b() {
        super.b();
        this.k.b();
    }

    public final boolean m(Enum r1, boolean z) {
        return this.g.getBoolean(r1.name(), z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public final List n(Enum r3, List list) {
        JSONArray jSONArray = null;
        String strF = f(r3.name(), null);
        if (strF != null) {
            try {
                jSONArray = new JSONArray(strF);
            } catch (JSONException unused) {
            }
        }
        if (jSONArray != null) {
            list = new ArrayList(jSONArray.length());
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    list.add(Integer.valueOf(jSONArray.getInt(i)));
                } catch (Throwable unused2) {
                }
            }
        }
        return list;
    }

    public final long o(Enum r3, long j) {
        Number numberValueOf;
        try {
            numberValueOf = Long.valueOf(e(r3.name(), j));
        } catch (ClassCastException unused) {
            numberValueOf = Integer.valueOf(this.d(r3.name(), (int) j));
        }
        return numberValueOf.longValue();
    }

    public final int p() {
        return (int) o(PmsKey.f60maxdescriptionlength, HttpStatus.SC_BAD_REQUEST);
    }

    public final String q(Enum r1, String str) {
        String strV = v(r1, str);
        if (strV != null) {
            return strV;
        }
        throw new IllegalArgumentException(("got null string value for " + r1).toString());
    }

    public final List r(Enum r2, List list) {
        List listG = g(r2.name(), list);
        if (listG != null) {
            return listG;
        }
        throw new IllegalArgumentException(("got null stringlist value for " + r2).toString());
    }

    public final boolean s() {
        return m(PmsKey.f29draftssyncenabled, false);
    }

    public final boolean t() {
        return m(PmsKey.f98safemodeenabled, false);
    }

    public final boolean u() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    public final String v(Enum r1, String str) {
        return f(r1.name(), str);
    }
}
