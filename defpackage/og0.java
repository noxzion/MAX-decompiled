package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.graphics.drawable.IconCompat;
import androidx.media3.common.VideoFrameProcessingException;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class og0 implements v4, c6c, l4f, icf {
    public final /* synthetic */ int a;
    public int b;
    public Object c;

    public /* synthetic */ og0(char c, int i) {
        this.a = i;
    }

    public static ga9 H() {
        og9 og9Var = og9.a;
        og9Var.getClass();
        return new ga9(og9Var);
    }

    public void A() {
        t12 t12Var = t12.c;
        char[] cArr = (char[]) this.c;
        synchronized (t12Var) {
            int i = t12Var.a;
            if (cArr.length + i < zr.a) {
                t12Var.a = i + cArr.length;
                ((lr) t12Var.b).b(cArr);
            }
        }
    }

    public synchronized void B(StringBuilder sb) {
        try {
            sb.append("Previously recorded ");
            sb.append(this.b);
            sb.append(" base apk paths.");
            if (this.b > 0) {
                sb.append(" Most recent ones:");
            }
            int i = 0;
            while (true) {
                String[] strArr = (String[]) this.c;
                if (i < strArr.length) {
                    int i2 = (this.b - i) - 1;
                    if (i2 >= 0) {
                        String str = strArr[i2 % strArr.length];
                        sb.append("\n");
                        sb.append(str);
                        sb.append(" (");
                        sb.append(new File(str).exists() ? "exists" : "does not exist");
                        sb.append(")");
                    }
                    i++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public hw9 C(int i) {
        bf3 bf3Var = (bf3) this.c;
        int i2 = this.b;
        bf3Var.d(i2, 6, i, 7);
        return new hw9(bf3Var, 6, i2, 4);
    }

    public hw9 D(int i) {
        bf3 bf3Var = (bf3) this.c;
        int i2 = this.b;
        bf3Var.d(i2, 6, i, 6);
        return new hw9(bf3Var, 6, i2, 4);
    }

    public hw9 E(int i) {
        bf3 bf3Var = (bf3) this.c;
        int i2 = this.b;
        bf3Var.d(i2, 3, i, 4);
        return new hw9(bf3Var, 3, i2, 4);
    }

    @Override // defpackage.l4f
    public void F(long j) {
    }

    public hw9 G(int i) {
        bf3 bf3Var = (bf3) this.c;
        int i2 = this.b;
        bf3Var.d(i2, 3, i, 3);
        return new hw9(bf3Var, 3, i2, 4);
    }

    public void I() {
        ((bf3) this.c).g(this.b).d.W = 2;
    }

    @Override // defpackage.l4f
    public void J() {
    }

    public void K(String str) {
        int length = str.length();
        if (length == 0) {
            return;
        }
        r(this.b, length);
        str.getChars(0, str.length(), (char[]) this.c, this.b);
        this.b += length;
    }

    @Override // defpackage.l4f
    public void L() {
        pqe pqeVar = (pqe) this.c;
        int i = this.b;
        jc4 jc4Var = pqeVar.E0;
        jc4Var.getClass();
        synchronized (jc4Var) {
            try {
                oyb.k(oze.l(jc4Var.g, i));
                boolean z = false;
                oyb.k(jc4Var.o != -1);
                ((ic4) jc4Var.g.get(i)).b = true;
                int i2 = 0;
                while (true) {
                    if (i2 >= jc4Var.g.size()) {
                        z = true;
                        break;
                    } else if (!((ic4) jc4Var.g.valueAt(i2)).b) {
                        break;
                    } else {
                        i2++;
                    }
                }
                jc4Var.h = z;
                if (((ic4) jc4Var.g.get(jc4Var.o)).a.isEmpty()) {
                    if (i == jc4Var.o) {
                        jc4Var.c();
                    }
                    if (z) {
                        jc4Var.a.k();
                        return;
                    }
                }
                if (i != jc4Var.o && ((ic4) jc4Var.g.get(i)).a.size() == 1) {
                    jc4Var.f.v(new ec4(jc4Var, 2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.icf
    public zg9 a(int i) {
        zg9 zg9Var = (zg9) ((SparseArray) this.c).get(i);
        if (zg9Var != null) {
            return zg9Var;
        }
        throw new IllegalArgumentException(wn6.h(i, "Cannot find the wrapper for global view type "));
    }

    @Override // defpackage.icf
    public hcf b(zg9 zg9Var) {
        stf stfVar = new stf();
        stfVar.o = this;
        stfVar.a = new SparseIntArray(1);
        stfVar.b = new SparseIntArray(1);
        stfVar.c = zg9Var;
        return stfVar;
    }

    @Override // defpackage.l4f
    public void c(VideoFrameProcessingException videoFrameProcessingException) {
        pqe pqeVar = (pqe) this.c;
        pqeVar.getClass();
        pqeVar.Y.execute(new zo5(pqeVar, 29, videoFrameProcessingException));
    }

    @Override // defpackage.v4
    public boolean d(View view) {
        ((BottomSheetBehavior) this.c).K(this.b);
        return true;
    }

    public hw9 e(int i) {
        bf3 bf3Var = (bf3) this.c;
        int i2 = this.b;
        bf3Var.d(i2, 4, i, 4);
        return new hw9(bf3Var, 4, i2, 4);
    }

    public hw9 f(int i) {
        bf3 bf3Var = (bf3) this.c;
        int i2 = this.b;
        bf3Var.d(i2, 4, i, 3);
        return new hw9(bf3Var, 4, i2, 4);
    }

    public ia9 g() {
        Map mapG = ((pa2) this.c).g();
        ha9 ha9Var = new ha9(this.b);
        ia9 ia9Var = new ia9(mapG);
        ia9Var.Y = ha9Var;
        return ia9Var;
    }

    public void h() {
        ((bf3) this.c).g(this.b).d.l0 = true;
    }

    @Override // defpackage.c6c
    public boolean i(UnsatisfiedLinkError unsatisfiedLinkError, ild[] ildVarArr) {
        int i;
        c6c[] c6cVarArr;
        do {
            i = this.b;
            c6cVarArr = (c6c[]) this.c;
            if (i >= c6cVarArr.length) {
                return false;
            }
            this.b = i + 1;
        } while (!c6cVarArr[i].i(unsatisfiedLinkError, ildVarArr));
        return true;
    }

    public void j(InputStream inputStream, OutputStream outputStream) {
        w66 w66Var = (w66) this.c;
        int i = this.b;
        byte[] bArr = (byte[]) w66Var.get(i);
        while (true) {
            try {
                int i2 = inputStream.read(bArr, 0, i);
                if (i2 == -1) {
                    return;
                } else {
                    outputStream.write(bArr, 0, i2);
                }
            } finally {
                w66Var.g(bArr);
            }
        }
    }

    public int k() {
        w51 w51Var = (w51) this.c;
        int i = w51Var.P0.a;
        int i2 = this.b;
        if (i != 0) {
            return i2;
        }
        if (w51Var.M0.j() == 0 || w51Var.M0.j() == 1) {
            return 1;
        }
        if (w51Var.M0.j() == 2) {
            return 2;
        }
        return i2;
    }

    public gn9 l(kc8 kc8Var, t33 t33Var) {
        v1d v1dVar = t33Var.a;
        oyb.d(v1dVar != null && v1dVar.a == 0);
        v1dVar.getClass();
        Service service = (Service) this.c;
        IconCompat iconCompatC = IconCompat.c(service, t33Var.d);
        Intent intent = new Intent("androidx.media3.session.CUSTOM_NOTIFICATION_ACTION");
        intent.setData(kc8Var.a.b);
        intent.setComponent(new ComponentName(service, service.getClass()));
        intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION", v1dVar.b);
        intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS", v1dVar.c);
        int i = this.b + 1;
        this.b = i;
        return new gn9(iconCompatC, t33Var.f, PendingIntent.getService(service, i, intent, 134217728 | (oze.a >= 23 ? 67108864 : 0)));
    }

    public gn9 m(kc8 kc8Var, IconCompat iconCompat, CharSequence charSequence, int i) {
        return new gn9(iconCompat, charSequence, n(kc8Var, i));
    }

    public PendingIntent n(kc8 kc8Var, long j) {
        int i = (j == 8 || j == 9) ? 87 : (j == 6 || j == 7) ? 88 : j == 3 ? 86 : j == 12 ? 90 : j == 11 ? 89 : j == 1 ? 85 : 0;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setData(kc8Var.a.b);
        Service service = (Service) this.c;
        intent.setComponent(new ComponentName(service, service.getClass()));
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, i));
        int i2 = oze.a;
        if (i2 < 26 || j != 1 || kc8Var.c().u()) {
            return PendingIntent.getService(service, i, intent, i2 >= 23 ? 67108864 : 0);
        }
        return PendingIntent.getForegroundService(service, i, intent, 67108864);
    }

    @Override // defpackage.l4f
    public void o(int i, int i2) {
    }

    public hw9 p(int i) {
        bf3 bf3Var = (bf3) this.c;
        int i2 = this.b;
        bf3Var.d(i2, 7, i, 7);
        return new hw9(bf3Var, 7, i2, 4);
    }

    public hw9 q(int i) {
        bf3 bf3Var = (bf3) this.c;
        int i2 = this.b;
        bf3Var.d(i2, 7, i, 6);
        return new hw9(bf3Var, 7, i2, 4);
    }

    public void r(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.c;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            this.c = Arrays.copyOf(cArr, i3);
        }
    }

    public void s(xm8 xm8Var, long j) {
        i22 i22VarB = ((nqc) ((kae) this.c)).f().B(xm8Var.a.x0);
        List listSingletonList = Collections.singletonList(xm8Var);
        if (i22VarB == null) {
            udd.r("og0", "Chat can't be null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("ru.ok.tamtam.extra.CHAT_ID", i22VarB.a);
        bundle.putLong("ru.ok.tamtam.extra.ATTACH_ID", j);
        bundle.putBoolean("ru.ok.tamtam.extra.NOTIFY", true);
        ArrayList arrayList = new ArrayList(listSingletonList.size());
        Iterator it = listSingletonList.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(Long.valueOf(((xm8) it.next()).a.b));
            } catch (Throwable th) {
                throw new RuntimeException(th);
            }
        }
    }

    public int t() {
        int i = this.b;
        if (i != 0) {
            return ((int[]) this.c)[i - 1];
        }
        throw new NoSuchElementException();
    }

    public String toString() {
        switch (this.a) {
            case 9:
                return new String((char[]) this.c, 0, this.b);
            default:
                return super.toString();
        }
    }

    public int u() {
        int i = this.b;
        if (i == 0) {
            throw new NoSuchElementException();
        }
        int[] iArr = (int[]) this.c;
        int i2 = i - 1;
        this.b = i2;
        return iArr[i2];
    }

    public void v(int i) {
        int i2 = this.b;
        if (i2 == 0) {
            throw new NoSuchElementException();
        }
        ((int[]) this.c)[i2 - 1] = i;
    }

    public void w(int i) {
        int[] iArr = (int[]) this.c;
        int length = iArr.length;
        if (this.b >= length) {
            int[] iArr2 = new int[length * 2];
            System.arraycopy(iArr, 0, iArr2, 0, length);
            this.c = iArr2;
            iArr = iArr2;
        }
        int i2 = this.b;
        this.b = i2 + 1;
        iArr[i2] = i;
    }

    public long x(q74 q74Var) {
        yze yzeVar = (yze) this.c;
        int i = 0;
        q74Var.r(yzeVar.a, 0, 1, false);
        int i2 = yzeVar.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        q74Var.r(yzeVar.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (yzeVar.a[i] & 255) + (i5 << 8);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public long y(r74 r74Var) {
        ija ijaVar = (ija) this.c;
        int i = 0;
        r74Var.r(ijaVar.a, 0, 1, false);
        int i2 = ijaVar.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        r74Var.r(ijaVar.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (ijaVar.a[i] & 255) + (i5 << 8);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public synchronized boolean z(String str) {
        for (String str2 : (String[]) this.c) {
            if (str.equals(str2)) {
                return false;
            }
        }
        StringBuilder sb = new StringBuilder("Recording new base apk path: ");
        sb.append(str);
        sb.append("\n");
        B(sb);
        String[] strArr = (String[]) this.c;
        int i = this.b;
        strArr[i % strArr.length] = str;
        this.b = i + 1;
        return true;
    }

    public /* synthetic */ og0(int i, int i2, Object obj) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    public /* synthetic */ og0(int i, Serializable serializable, int i2) {
        this.a = i2;
        this.b = i;
        this.c = serializable;
    }

    public /* synthetic */ og0(int i, Object obj) {
        this.a = i;
        this.c = obj;
        this.b = 0;
    }

    public og0(pa2 pa2Var) {
        this.a = 12;
        this.c = pa2Var;
        this.b = 2;
    }

    public og0(int i, byte[] bArr) {
        this.a = 17;
        if (bArr == null) {
            throw new IllegalArgumentException("Illegal 'value' value: null");
        }
        if (i != 0) {
            this.c = bArr;
            this.b = i;
            return;
        }
        throw new IllegalArgumentException("Illegal 'format' value: null");
    }

    public og0(nd3 nd3Var, int i) {
        this.a = 22;
        a24.o(nd3Var);
        this.c = nd3Var;
        this.b = i;
    }

    public og0(int i, byte b) {
        this.a = i;
        switch (i) {
            case 6:
                this.c = new Object();
                this.b = 0;
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                this.b = 50;
                break;
            case 18:
                this.c = new int[8];
                break;
            case 19:
                this.c = new yze(8);
                break;
            case 20:
                this.c = new ija(8);
                break;
            default:
                this.c = new String[5];
                this.b = 0;
                break;
        }
    }

    public og0(w66 w66Var) {
        this.a = 15;
        ez3.j(true);
        this.b = 16384;
        this.c = w66Var;
    }

    public og0(int i) {
        this.a = 11;
        ((o2a) vl.b()).p().getClass();
        kae kaeVarB = oae.b();
        this.c = kaeVarB;
        this.b = i;
        ((nqc) kaeVarB).b();
        ((o2a) vl.b()).g();
    }

    public og0(Notification notification) {
        this.a = 10;
        this.b = MultiFileUploader.MSG_TRY_UPLOAD_NEXT;
        notification.getClass();
        this.c = notification;
    }
}
