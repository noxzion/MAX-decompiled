package defpackage;

import android.location.Location;
import android.os.Parcel;
import android.util.SparseLongArray;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import java.util.NoSuchElementException;
import org.apache.http.entity.ContentLengthStrategy;
import org.webrtc.MediaStreamTrack;

/* loaded from: classes2.dex */
public final class dr9 implements j26, gw3, g28, h75, x89, dja, n8c {
    public static dr9 Y;
    public static dr9 Z;
    public final /* synthetic */ int a;
    public static final dr9 b = new dr9(1);
    public static final dr9 c = new dr9(2);
    public static final dr9 o = new dr9(4);
    public static final dr9 X = new dr9(5);
    public static final /* synthetic */ dr9 w0 = new dr9(19);

    public /* synthetic */ dr9(int i) {
        this.a = i;
    }

    public static final void a(File... fileArr) {
        for (File file : fileArr) {
            if (file.exists()) {
                try {
                    h2g.h(file);
                } catch (IOException unused) {
                    file.toString();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.lr c(java.io.File... r13) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr9.c(java.io.File[]):lr");
    }

    public static final String e(og0 og0Var) {
        int[] iArr;
        StringBuilder sb = new StringBuilder();
        int i = og0Var.b;
        if (i < 0) {
            throw new IllegalArgumentException(wn6.h(i, "Illegal Capacity: "));
        }
        int[] iArr2 = new int[Math.max(i, 8)];
        int i2 = 0;
        while (og0Var.b != 0) {
            int iU = og0Var.u();
            int length = iArr2.length;
            if (i2 < length) {
                iArr = iArr2;
            } else {
                iArr = new int[length * 2];
                System.arraycopy(iArr2, 0, iArr, 0, length);
                iArr2 = iArr;
            }
            iArr2[i2] = iU;
            i2++;
            iArr2 = iArr;
        }
        while (i2 != 0) {
            if (i2 == 0) {
                throw new NoSuchElementException();
            }
            i2--;
            int i3 = iArr2[i2];
            String str = "";
            switch (i3) {
                case 0:
                case 2:
                    break;
                case 1:
                    str = "=";
                    break;
                case 3:
                case 5:
                    str = "{";
                    break;
                case 4:
                    str = "{:";
                    break;
                case 6:
                case 7:
                    str = "[";
                    break;
                default:
                    throw new IllegalArgumentException(wn6.h(i3, ""));
            }
            sb.append(str);
            og0Var.w(i3);
        }
        return sb.toString();
    }

    public static yfd h(cc9 cc9Var) {
        xfd xfdVar = new xfd();
        xfdVar.a = cc9Var.f;
        xfdVar.c = cc9Var.b;
        xfdVar.d = cc9Var.c;
        xfdVar.b = cc9Var.e;
        xfdVar.e = cc9Var.g;
        xfdVar.f = cc9Var.d;
        return new yfd(xfdVar);
    }

    public static String j(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            try {
                th.printStackTrace(printWriter);
                printWriter.flush();
                String str = "\n" + h0e.B0(stringWriter.toString()).toString();
                urd.l(printWriter, null);
                return str;
            } finally {
            }
        } catch (Throwable unused) {
            return "\ncould not get stacktrace from error: " + th;
        }
    }

    @Override // defpackage.h75
    public ape B(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.h75
    public void K(utc utcVar) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.n8c
    public void accept(Object obj, Object obj2) {
        ib5 ib5Var;
        vde vdeVar = (vde) obj2;
        v2g v2gVar = (v2g) obj;
        i97 i97Var = new i97(Long.MAX_VALUE, 0, false, null);
        ib5[] ib5VarArrH = v2gVar.h();
        ib5 ib5Var2 = null;
        if (ib5VarArrH != null) {
            int i = 0;
            while (true) {
                if (i >= ib5VarArrH.length) {
                    ib5Var = null;
                    break;
                }
                ib5Var = ib5VarArrH[i];
                if ("location_updates_with_callback".equals(ib5Var.a)) {
                    break;
                } else {
                    i++;
                }
            }
            if (ib5Var != null && ib5Var.b() >= 1) {
                g6g g6gVar = (g6g) v2gVar.o();
                d3g d3gVar = new d3g(4, null, new r2g(1, vdeVar), null, null);
                Parcel parcelG0 = g6gVar.G0();
                t1g.b(parcelG0, i97Var);
                t1g.b(parcelG0, d3gVar);
                g6gVar.H0(parcelG0, 90);
                return;
            }
        }
        ib5[] ib5VarArrH2 = v2gVar.h();
        if (ib5VarArrH2 != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= ib5VarArrH2.length) {
                    break;
                }
                ib5 ib5Var3 = ib5VarArrH2[i2];
                if ("get_last_location_with_request".equals(ib5Var3.a)) {
                    ib5Var2 = ib5Var3;
                    break;
                }
                i2++;
            }
            if (ib5Var2 != null && ib5Var2.b() >= 1) {
                g6g g6gVar2 = (g6g) v2gVar.o();
                r2g r2gVar = new r2g(1, vdeVar);
                Parcel parcelG02 = g6gVar2.G0();
                t1g.b(parcelG02, i97Var);
                parcelG02.writeStrongBinder(r2gVar);
                g6gVar2.H0(parcelG02, 82);
                return;
            }
        }
        g6g g6gVar3 = (g6g) v2gVar.o();
        Parcel parcelG03 = g6gVar3.G0();
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                g6gVar3.d.transact(7, parcelG03, parcelObtain, 0);
                parcelObtain.readException();
                parcelG03.recycle();
                Location location = (Location) t1g.a(parcelObtain, Location.CREATOR);
                parcelObtain.recycle();
                vdeVar.b(location);
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                throw e;
            }
        } catch (Throwable th) {
            parcelG03.recycle();
            throw th;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 1:
                return (qmc) ((nbe) ((mbe) y93.g.getValue())).c.getValue();
            default:
                return ms9.j((List) obj);
        }
    }

    @Override // defpackage.dja
    public Object b() {
        throw new RuntimeException("No update");
    }

    @Override // defpackage.dja
    public boolean d() {
        return false;
    }

    @Override // defpackage.x89
    public Object f(ws8 ws8Var) {
        return Long.valueOf(jjd.J(ws8Var, 0L));
    }

    @Override // defpackage.g28
    public i28 g(e28 e28Var) {
        String string;
        if (mze.a < 31) {
            return new kk9().g(e28Var);
        }
        int iG = b49.g(e28Var.c.A0);
        switch (iG) {
            case ContentLengthStrategy.CHUNKED /* -2 */:
                string = "none";
                break;
            case -1:
                string = "unknown";
                break;
            case 0:
                string = "default";
                break;
            case 1:
                string = MediaStreamTrack.AUDIO_TRACK_KIND;
                break;
            case 2:
                string = MediaStreamTrack.VIDEO_TRACK_KIND;
                break;
            case 3:
                string = "text";
                break;
            case 4:
                string = "image";
                break;
            case 5:
                string = "metadata";
                break;
            case 6:
                string = "camera motion";
                break;
            default:
                if (iG < 10000) {
                    string = "?";
                    break;
                } else {
                    StringBuilder sb = new StringBuilder(20);
                    sb.append("custom (");
                    sb.append(iG);
                    sb.append(")");
                    string = sb.toString();
                    break;
                }
        }
        String strValueOf = String.valueOf(string);
        if (strValueOf.length() != 0) {
            "Creating an asynchronous MediaCodec adapter for track type ".concat(strValueOf);
        }
        cx cxVar = new cx(iG, 0);
        cx cxVar2 = new cx(iG, 2);
        nu7 nu7Var = new nu7();
        nu7Var.a = cxVar;
        nu7Var.b = cxVar2;
        return nu7Var.g(e28Var);
    }

    @Override // defpackage.dja
    public Object i() {
        return null;
    }

    @Override // defpackage.h75
    public void w() {
        throw new UnsupportedOperationException();
    }

    public dr9() {
        this.a = 15;
        new SparseLongArray();
    }
}
