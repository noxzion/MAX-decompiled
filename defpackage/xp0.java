package defpackage;

import androidx.appcompat.widget.ActionMenuView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeoutException;
import org.webrtc.VideoEncoderObserver;

/* loaded from: classes.dex */
public class xp0 implements gf5, i36, n96, m96, py4, VideoEncoderObserver, gm8 {
    public boolean a;
    public Object b;

    @Override // defpackage.i36, defpackage.zhd
    public void a(Object obj) {
        List list = (List) obj;
        list.getClass();
        ArrayList arrayList = new ArrayList(list);
        if (this.a) {
            arrayList.removeAll(Collections.singleton(null));
        }
        ((sn1) this.b).b(arrayList);
    }

    public void b(mn4 mn4Var) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        ez3.m(size, arrayList.size() + 1);
        arrayList.add(size, mn4Var);
        if (this.a) {
            mn4Var.g();
        }
    }

    public mn4 c(int i) {
        return (mn4) ((ArrayList) this.b).get(i);
    }

    @Override // defpackage.py4
    public void d() {
        if (this.a) {
            return;
        }
        this.a = true;
        ArrayList arrayList = new ArrayList(3);
        for (int i = 0; i < 3; i++) {
            arrayList.add(new bdd(i));
        }
        ((i41) this.b).E(arrayList);
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        boolean z = th instanceof TimeoutException;
        sn1 sn1Var = (sn1) this.b;
        if (z) {
            sn1Var.d(th);
        } else {
            sn1Var.b(Collections.emptyList());
        }
    }

    @Override // defpackage.gm8
    public void f(pl8 pl8Var, boolean z) {
        i7 i7Var;
        if (this.a) {
            return;
        }
        this.a = true;
        wle wleVar = (wle) this.b;
        ActionMenuView actionMenuView = wleVar.f.a.a;
        if (actionMenuView != null && (i7Var = actionMenuView.w0) != null) {
            i7Var.g();
            f7 f7Var = i7Var.I0;
            if (f7Var != null && f7Var.b()) {
                f7Var.j.dismiss();
            }
        }
        wleVar.g.onPanelClosed(108, pl8Var);
        this.a = false;
    }

    @Override // defpackage.py4
    public void g() {
        if (this.a) {
            this.a = false;
            ((i41) this.b).E(hw4.a);
        }
    }

    @Override // defpackage.gf5
    public void h(File file) {
        m64 m64Var;
        k64 k64VarG;
        if (this.a && (k64VarG = m64.g((m64Var = (m64) this.b), file)) != null) {
            String str = k64VarG.b;
            if (str != ".tmp") {
                ez3.o(str == ".cnt");
                return;
            }
            long jLastModified = file.lastModified();
            m64Var.e.getClass();
            if (jLastModified > System.currentTimeMillis() - m64.f) {
                return;
            }
        }
        file.delete();
    }

    @Override // defpackage.m96
    public void i() {
        if (this.a) {
            ((w4g) this.b).i();
        }
    }

    public void j() {
        this.a = true;
    }

    @Override // defpackage.m96
    public void k(p96 p96Var) {
        if (this.a) {
            ((w4g) this.b).k(p96Var);
        }
    }

    @Override // defpackage.gf5
    public void l(File file) {
        if (this.a || !file.equals(((m64) this.b).c)) {
            return;
        }
        this.a = true;
    }

    @Override // defpackage.n96
    public synchronized void m() {
        if (this.a) {
            ((w4g) this.b).m();
        }
    }

    @Override // defpackage.gf5
    public void n(File file) {
        m64 m64Var = (m64) this.b;
        if (!m64Var.a.equals(file) && !this.a) {
            file.delete();
        }
        if (this.a && file.equals(m64Var.c)) {
            this.a = false;
        }
    }

    public void o() {
        this.a = false;
    }

    @Override // org.webrtc.VideoEncoderObserver
    public void onEncoderChanged(VideoEncoderObserver.EncoderInfo encoderInfo) {
        zla zlaVar = (zla) this.b;
        xwb xwbVar = zlaVar.O0;
        StringBuilder sb = new StringBuilder("Encoder for ");
        boolean z = this.a;
        sb.append(z ? "camera" : "screen share");
        sb.append(" updated: ");
        sb.append(encoderInfo.getEncoderType());
        sb.append(", ");
        sb.append(encoderInfo.getImplementationName());
        sb.append(", isHw: ");
        sb.append(encoderInfo.isHardwareAccelerated());
        xwbVar.log("PCRTCClient", sb.toString());
        if (z) {
            zlaVar.i("onCameraEncoderInfoChanged", new tyf(zlaVar, new sla(this, 5, encoderInfo), 1));
        }
    }

    @Override // defpackage.m96
    public synchronized void p() {
        if (this.a) {
            ((w4g) this.b).p();
        }
    }

    public void q() {
        this.a = false;
    }

    public void r() {
        if (this.a) {
            return;
        }
        this.a = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) this.b;
            if (i >= arrayList.size()) {
                return;
            }
            ((mn4) arrayList.get(i)).g();
            i++;
        }
    }

    @Override // org.webrtc.VideoEncoderObserver
    public void release() {
        ((zla) this.b).O0.log("PCRTCClient", "Encoder observer released isCamera=(" + this.a + ")");
    }

    @Override // defpackage.n96
    public synchronized void s(p96 p96Var, long j) {
        if (this.a) {
            ((w4g) this.b).s(p96Var, j);
        }
    }

    public void t() {
        if (!this.a) {
            return;
        }
        int i = 0;
        this.a = false;
        while (true) {
            ArrayList arrayList = (ArrayList) this.b;
            if (i >= arrayList.size()) {
                return;
            }
            ((mn4) arrayList.get(i)).h();
            i++;
        }
    }

    public void u(char c) {
        og0 og0Var = (og0) this.b;
        og0Var.r(og0Var.b, 1);
        char[] cArr = (char[]) og0Var.c;
        int i = og0Var.b;
        og0Var.b = i + 1;
        cArr[i] = c;
    }

    public void v(String str) {
        ((og0) this.b).K(str);
    }

    public void w(String str) {
        byte b;
        og0 og0Var = (og0) this.b;
        og0Var.getClass();
        og0Var.r(og0Var.b, str.length() + 2);
        char[] cArr = (char[]) og0Var.c;
        int i = og0Var.b;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            byte[] bArr = c0e.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i5 = i4 - i2; i5 < length2; i5++) {
                    og0Var.r(i4, 2);
                    char cCharAt = str.charAt(i5);
                    byte[] bArr2 = c0e.b;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i6 = i4 + 1;
                        ((char[]) og0Var.c)[i4] = cCharAt;
                        i4 = i6;
                    } else {
                        if (b == 1) {
                            String str2 = c0e.a[cCharAt];
                            og0Var.r(i4, str2.length());
                            str2.getChars(0, str2.length(), (char[]) og0Var.c, i4);
                            int length3 = str2.length() + i4;
                            og0Var.b = length3;
                            i4 = length3;
                        } else {
                            char[] cArr2 = (char[]) og0Var.c;
                            cArr2[i4] = '\\';
                            cArr2[i4 + 1] = (char) b;
                            i4 += 2;
                            og0Var.b = i4;
                        }
                    }
                }
                og0Var.r(i4, 1);
                ((char[]) og0Var.c)[i4] = '\"';
                og0Var.b = i4 + 1;
                return;
            }
            i4++;
        }
        cArr[i3] = '\"';
        og0Var.b = i3 + 1;
    }

    @Override // defpackage.gm8
    public boolean x(pl8 pl8Var) {
        ((wle) this.b).g.onMenuOpened(108, pl8Var);
        return true;
    }

    public void y() {
    }

    public void z() {
    }

    public /* synthetic */ xp0(Object obj, boolean z) {
        this.b = obj;
        this.a = z;
    }

    public xp0(boolean z, my7 my7Var) {
        this.a = z;
        this.b = my7Var;
    }

    public xp0(og0 og0Var) {
        this.b = og0Var;
        this.a = true;
    }

    public xp0() {
        this.a = false;
        this.b = new ArrayList();
    }
}
