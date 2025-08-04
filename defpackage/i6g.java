package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaFormat;
import android.net.Uri;
import android.util.Log;
import android.view.Surface;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;
import androidx.media3.transformer.ExportException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class i6g implements k13 {
    public static i6g X;
    public Object a;
    public int b;
    public Object c;
    public Object o;

    public static ExportException e(xu5 xu5Var, String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str);
        String string = xu5Var.toString();
        String str2 = xu5Var.n;
        str2.getClass();
        return ExportException.c(illegalArgumentException, 3003, new od3(string, null, c49.k(str2), true));
    }

    public static synchronized i6g g(Context context) {
        try {
            if (X == null) {
                ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new zf9("MessengerIpcClient", 0)));
                i6g i6gVar = new i6g();
                i6gVar.o = new o5g(i6gVar);
                i6gVar.b = 1;
                i6gVar.c = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                i6gVar.a = context.getApplicationContext();
                X = i6gVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return X;
    }

    public String a(int i, long j, long j2, String str) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            String[] strArr = (String[]) this.a;
            int i3 = this.b;
            if (i2 >= i3) {
                sb.append(strArr[i3]);
                return sb.toString();
            }
            sb.append(strArr[i2]);
            int i4 = ((int[]) this.c)[i2];
            if (i4 == 1) {
                sb.append(str);
            } else {
                String[] strArr2 = (String[]) this.o;
                if (i4 == 2) {
                    sb.append(String.format(Locale.US, strArr2[i2], Long.valueOf(j)));
                } else if (i4 == 3) {
                    sb.append(String.format(Locale.US, strArr2[i2], Integer.valueOf(i)));
                } else if (i4 == 4) {
                    sb.append(String.format(Locale.US, strArr2[i2], Long.valueOf(j2)));
                }
            }
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        if (defpackage.oze.d.startsWith("SM-F936") != false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    @Override // defpackage.k13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.w54 b(defpackage.xu5 r8, android.view.Surface r9, boolean r10) throws androidx.media3.transformer.ExportException {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6g.b(xu5, android.view.Surface, boolean):w54");
    }

    public w54 c(MediaFormat mediaFormat, xu5 xu5Var, Surface surface, boolean z) throws ExportException {
        po5 po5Var = ws6.b;
        e8c e8cVar = e8c.X;
        xu5Var.n.getClass();
        try {
            ArrayList arrayListH = g38.h(xu5Var, g38.g((pv0) this.o, xu5Var, false, false));
            if (arrayListH.isEmpty()) {
                throw e(xu5Var, "No decoders for format");
            }
            if (z) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < arrayListH.size(); i++) {
                    p28 p28Var = (p28) arrayListH.get(i);
                    if (!p28Var.g) {
                        arrayList.add(p28Var);
                    }
                }
                if (!arrayList.isEmpty()) {
                    arrayListH = arrayList;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Context context = (Context) this.a;
            for (p28 p28Var2 : arrayListH.subList(0, 1)) {
                mediaFormat.setString("mime", p28Var2.c);
                try {
                    w54 w54Var = new w54(context, xu5Var, mediaFormat, p28Var2.a, true, surface);
                    w54Var.b();
                    ((hs1) this.c).getClass();
                    return w54Var;
                } catch (ExportException e) {
                    arrayList2.add(e);
                }
            }
            throw ((ExportException) arrayList2.get(0));
        } catch (MediaCodecUtil$DecoderQueryException e2) {
            ez3.B("Error querying decoders", e2);
            throw e(xu5Var, "Querying codecs failed");
        }
    }

    @Override // defpackage.k13
    public w54 d(xu5 xu5Var) {
        return c(iu7.l(xu5Var), xu5Var, null, false);
    }

    public dhd f(Resources resources, mbe mbeVar) {
        sd0 sd0Var = (sd0) this.o;
        if (sd0Var != null) {
            return dhd.g(sd0Var);
        }
        Drawable drawable = (Drawable) this.c;
        if (drawable != null) {
            sd0 sd0Var2 = new sd0(drawable);
            this.o = sd0Var2;
            return dhd.g(sd0Var2);
        }
        if (((Uri) this.a) == null) {
            sd0 sd0Var3 = new sd0(new ColorDrawable(this.b));
            this.o = sd0Var3;
            return dhd.g(sd0Var3);
        }
        phd phdVarH = new mv9(2, new m5(12, this)).h(new ss8(14, resources));
        mbeVar.getClass();
        nbe nbeVar = (nbe) mbeVar;
        return new mhd(phdVarH.m(nbeVar.a()).i(nbeVar.b()), new ss8(15, this), 2);
    }

    public synchronized n6g h(v5g v5gVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Queueing ".concat(v5gVar.toString());
            }
            if (!((o5g) this.o).d(v5gVar)) {
                o5g o5gVar = new o5g(this);
                this.o = o5gVar;
                o5gVar.d(v5gVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return v5gVar.b.a;
    }
}
