package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Range;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;
import kotlinx.serialization.MissingFieldException;
import org.json.HTTP;

/* loaded from: classes.dex */
public final class b9 implements s3e, m15 {
    public Object X;
    public Object Y;
    public Object Z;
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object o;

    public /* synthetic */ b9() {
        this.a = 4;
    }

    public int A(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.X;
        int size = arrayList.size();
        while (i2 < size) {
            a9 a9Var = (a9) arrayList.get(i2);
            int i3 = a9Var.a;
            if (i3 == 8) {
                int i4 = a9Var.b;
                if (i4 == i) {
                    i = a9Var.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (a9Var.d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = a9Var.b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = a9Var.d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += a9Var.d;
                }
            }
            i2++;
        }
        return i;
    }

    public ColorStateList B() {
        od3 od3Var = (od3) this.Y;
        if (od3Var != null) {
            return (ColorStateList) od3Var.d;
        }
        return null;
    }

    public PorterDuff.Mode C() {
        od3 od3Var = (od3) this.Y;
        if (od3Var != null) {
            return (PorterDuff.Mode) od3Var.e;
        }
        return null;
    }

    public boolean D() {
        return ((ArrayList) this.o).size() > 0;
    }

    public boolean E() {
        int i = this.b;
        if (i != 1 && i != 2 && i != 4 && i != 3) {
            return false;
        }
        ArrayList arrayList = (ArrayList) this.o;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList2 = (ArrayList) this.X;
        int size2 = size + (arrayList2 == null ? 0 : arrayList2.size());
        ArrayList arrayList3 = (ArrayList) this.Y;
        return size2 + (arrayList3 == null ? 0 : arrayList3.size()) == 1;
    }

    public void F(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListH;
        View view = (View) this.c;
        ydc ydcVarD = ydc.D(view.getContext(), attributeSet, nwb.ViewBackgroundHelper, i, 0);
        TypedArray typedArray = (TypedArray) ydcVarD.c;
        View view2 = (View) this.c;
        Context context = view2.getContext();
        int[] iArr = nwb.ViewBackgroundHelper;
        WeakHashMap weakHashMap = eaf.a;
        z9f.d(view2, context, iArr, attributeSet, (TypedArray) ydcVarD.c, i, 0);
        try {
            if (typedArray.hasValue(nwb.ViewBackgroundHelper_android_background)) {
                this.b = typedArray.getResourceId(nwb.ViewBackgroundHelper_android_background, -1);
                gn gnVar = (gn) this.o;
                Context context2 = view.getContext();
                int i2 = this.b;
                synchronized (gnVar) {
                    colorStateListH = gnVar.a.h(context2, i2);
                }
                if (colorStateListH != null) {
                    O(colorStateListH);
                }
            }
            if (typedArray.hasValue(nwb.ViewBackgroundHelper_backgroundTint)) {
                t9f.q(view, ydcVarD.w(nwb.ViewBackgroundHelper_backgroundTint));
            }
            if (typedArray.hasValue(nwb.ViewBackgroundHelper_backgroundTintMode)) {
                t9f.r(view, bn4.c(typedArray.getInt(nwb.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
        } finally {
            ydcVarD.E();
        }
    }

    public tk6 G(long j) {
        if (this.b == 4) {
            this.b = 5;
            return new tk6(this, j);
        }
        throw new IllegalStateException(("state: " + this.b).toString());
    }

    public a9 H(Object obj, int i, int i2, int i3) {
        a9 a9Var = (a9) ((o0b) this.c).h();
        if (a9Var != null) {
            a9Var.a = i;
            a9Var.b = i2;
            a9Var.d = i3;
            a9Var.c = obj;
            return a9Var;
        }
        a9 a9Var2 = new a9();
        a9Var2.a = i;
        a9Var2.b = i2;
        a9Var2.d = i3;
        a9Var2.c = obj;
        return a9Var2;
    }

    public void I() {
        this.b = -1;
        O(null);
        i();
    }

    public void J(int i) {
        ColorStateList colorStateListH;
        this.b = i;
        gn gnVar = (gn) this.o;
        if (gnVar != null) {
            Context context = ((View) this.c).getContext();
            synchronized (gnVar) {
                colorStateListH = gnVar.a.h(context, i);
            }
        } else {
            colorStateListH = null;
        }
        O(colorStateListH);
        i();
    }

    public void K(a9 a9Var) {
        ((ArrayList) this.X).add(a9Var);
        int i = a9Var.a;
        ea6 ea6Var = (ea6) this.Y;
        if (i == 1) {
            ea6Var.L(a9Var.b, a9Var.d);
            return;
        }
        if (i == 2) {
            int i2 = a9Var.b;
            int i3 = a9Var.d;
            RecyclerView recyclerView = (RecyclerView) ea6Var.b;
            recyclerView.d0(i2, i3, false);
            recyclerView.z1 = true;
            return;
        }
        if (i == 4) {
            ea6Var.K(a9Var.b, a9Var.d, a9Var.c);
        } else if (i == 8) {
            ea6Var.M(a9Var.b, a9Var.d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + a9Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x000d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void L() {
        /*
            Method dump skipped, instructions count: 692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b9.L():void");
    }

    public void M(a9 a9Var) {
        a9Var.c = null;
        ((o0b) this.c).g(a9Var);
    }

    public void N(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            M((a9) list.get(i));
        }
        list.clear();
    }

    public void O(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((od3) this.X) == null) {
                this.X = new od3(2);
            }
            od3 od3Var = (od3) this.X;
            od3Var.d = colorStateList;
            od3Var.c = true;
        } else {
            this.X = null;
        }
        i();
    }

    public void P(ColorStateList colorStateList) {
        if (((od3) this.Y) == null) {
            this.Y = new od3(2);
        }
        od3 od3Var = (od3) this.Y;
        od3Var.d = colorStateList;
        od3Var.c = true;
        i();
    }

    public void Q(PorterDuff.Mode mode) {
        if (((od3) this.Y) == null) {
            this.Y = new od3(2);
        }
        od3 od3Var = (od3) this.Y;
        od3Var.e = mode;
        od3Var.b = true;
        i();
    }

    public int R(int i, int i2) {
        int i3;
        int i4;
        ArrayList arrayList = (ArrayList) this.X;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a9 a9Var = (a9) arrayList.get(size);
            int i5 = a9Var.a;
            if (i5 == 8) {
                int i6 = a9Var.b;
                int i7 = a9Var.d;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            a9Var.b = i6 + 1;
                            a9Var.d = i7 + 1;
                        } else if (i2 == 2) {
                            a9Var.b = i6 - 1;
                            a9Var.d = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        a9Var.d = i7 + 1;
                    } else if (i2 == 2) {
                        a9Var.d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        a9Var.b = i6 + 1;
                    } else if (i2 == 2) {
                        a9Var.b = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = a9Var.b;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= a9Var.d;
                    } else if (i5 == 2) {
                        i += a9Var.d;
                    }
                } else if (i2 == 1) {
                    a9Var.b = i8 + 1;
                } else if (i2 == 2) {
                    a9Var.b = i8 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            a9 a9Var2 = (a9) arrayList.get(size2);
            if (a9Var2.a == 8) {
                int i9 = a9Var2.d;
                if (i9 == a9Var2.b || i9 < 0) {
                    arrayList.remove(size2);
                    a9Var2.c = null;
                    ((o0b) this.c).g(a9Var2);
                }
            } else if (a9Var2.d <= 0) {
                arrayList.remove(size2);
                a9Var2.c = null;
                ((o0b) this.c).g(a9Var2);
            }
        }
        return i;
    }

    public void S(ye6 ye6Var, String str) {
        if (this.b != 0) {
            throw new IllegalStateException(("state: " + this.b).toString());
        }
        zs0 zs0Var = (zs0) this.Z;
        zs0Var.L(str).L(HTTP.CRLF);
        int size = ye6Var.size();
        for (int i = 0; i < size; i++) {
            zs0Var.L(ye6Var.b(i)).L(": ").L(ye6Var.d(i)).L(HTTP.CRLF);
        }
        zs0Var.L(HTTP.CRLF);
        this.b = 1;
    }

    @Override // defpackage.m15
    public tld a(xbc xbcVar) {
        if (!im6.a(xbcVar)) {
            return G(0L);
        }
        String strA = xbcVar.Y.a(org.apache.http.protocol.HTTP.TRANSFER_ENCODING);
        if (strA == null) {
            strA = null;
        }
        if (org.apache.http.protocol.HTTP.CHUNK_CODING.equalsIgnoreCase(strA)) {
            sm6 sm6Var = xbcVar.a.b;
            if (this.b == 4) {
                this.b = 5;
                return new sk6(this, sm6Var);
            }
            throw new IllegalStateException(("state: " + this.b).toString());
        }
        long j = nze.j(xbcVar);
        if (j != -1) {
            return G(j);
        }
        if (this.b == 4) {
            this.b = 5;
            ((c1c) this.X).k();
            return new uk6(this);
        }
        throw new IllegalStateException(("state: " + this.b).toString());
    }

    @Override // defpackage.m15
    public void b() {
        ((zs0) this.Z).flush();
    }

    @Override // defpackage.m15
    public fjd c(lac lacVar, long j) {
        d8 d8Var = lacVar.e;
        if (org.apache.http.protocol.HTTP.CHUNK_CODING.equalsIgnoreCase(lacVar.d.a(org.apache.http.protocol.HTTP.TRANSFER_ENCODING))) {
            if (this.b == 1) {
                this.b = 2;
                return new rk6(this);
            }
            throw new IllegalStateException(("state: " + this.b).toString());
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.b == 1) {
            this.b = 2;
            return new gd4(this);
        }
        throw new IllegalStateException(("state: " + this.b).toString());
    }

    @Override // defpackage.m15
    public void cancel() throws IOException {
        Socket socket = ((c1c) this.X).b;
        if (socket != null) {
            nze.d(socket);
        }
    }

    @Override // defpackage.m15
    public long d(xbc xbcVar) {
        if (!im6.a(xbcVar)) {
            return 0L;
        }
        String strA = xbcVar.Y.a(org.apache.http.protocol.HTTP.TRANSFER_ENCODING);
        if (strA == null) {
            strA = null;
        }
        if (org.apache.http.protocol.HTTP.CHUNK_CODING.equalsIgnoreCase(strA)) {
            return -1L;
        }
        return nze.j(xbcVar);
    }

    @Override // defpackage.m15
    public wbc e(boolean z) throws NumberFormatException, IOException {
        xw2 xw2Var = (xw2) this.c;
        int i = this.b;
        if (i != 1 && i != 3) {
            throw new IllegalStateException(("state: " + this.b).toString());
        }
        try {
            String strG = ((at0) xw2Var.c).G(xw2Var.b);
            xw2Var.b -= strG.length();
            jn jnVarC = lp.C(strG);
            int i2 = jnVarC.b;
            wbc wbcVar = new wbc();
            wbcVar.b = (vhb) jnVarC.c;
            wbcVar.c = i2;
            wbcVar.d = (String) jnVarC.o;
            wbcVar.f = xw2Var.Y().c();
            if (z && i2 == 100) {
                return null;
            }
            if (i2 == 100) {
                this.b = 3;
                return wbcVar;
            }
            this.b = 4;
            return wbcVar;
        } catch (EOFException e) {
            throw new IOException(rf0.h("unexpected end of stream on ", ((c1c) this.X).q.a.a.g()), e);
        }
    }

    @Override // defpackage.m15
    public c1c f() {
        return (c1c) this.X;
    }

    @Override // defpackage.m15
    public void g(lac lacVar) {
        Proxy.Type type = ((c1c) this.X).q.b.type();
        StringBuilder sb = new StringBuilder();
        sb.append(lacVar.c);
        sb.append(' ');
        sm6 sm6Var = lacVar.b;
        if (sm6Var.a || type != Proxy.Type.HTTP) {
            String strB = sm6Var.b();
            String strD = sm6Var.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        } else {
            sb.append(sm6Var);
        }
        sb.append(" HTTP/1.1");
        S(lacVar.d, sb.toString());
    }

    @Override // defpackage.s3e
    public Object get() {
        Range range = ((n80) this.X).a;
        e90 e90Var = (e90) this.Z;
        int i = e90Var.c;
        m80 m80Var = (m80) this.Y;
        int iL = gwf.L(i, m80Var.c, e90Var.e, m80Var.b, e90Var.d, range);
        oz2 oz2Var = new oz2();
        oz2Var.b = -1;
        String str = (String) this.c;
        if (str == null) {
            throw new NullPointerException("Null mimeType");
        }
        oz2Var.a = str;
        oz2Var.b = Integer.valueOf(this.b);
        kje kjeVar = (kje) this.o;
        if (kjeVar == null) {
            throw new NullPointerException("Null inputTimebase");
        }
        oz2Var.c = kjeVar;
        oz2Var.f = Integer.valueOf(m80Var.c);
        oz2Var.e = Integer.valueOf(m80Var.b);
        oz2Var.d = Integer.valueOf(iL);
        return oz2Var.e();
    }

    @Override // defpackage.m15
    public void h() {
        ((zs0) this.Z).flush();
    }

    public void i() {
        View view = (View) this.c;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((od3) this.X) != null) {
                if (((od3) this.Z) == null) {
                    this.Z = new od3(2);
                }
                od3 od3Var = (od3) this.Z;
                od3Var.d = null;
                od3Var.c = false;
                od3Var.e = null;
                od3Var.b = false;
                WeakHashMap weakHashMap = eaf.a;
                ColorStateList colorStateListG = t9f.g(view);
                if (colorStateListG != null) {
                    od3Var.c = true;
                    od3Var.d = colorStateListG;
                }
                PorterDuff.Mode modeH = t9f.h(view);
                if (modeH != null) {
                    od3Var.b = true;
                    od3Var.e = modeH;
                }
                if (od3Var.c || od3Var.b) {
                    gn.e(background, od3Var, view.getDrawableState());
                    return;
                }
            }
            od3 od3Var2 = (od3) this.Y;
            if (od3Var2 != null) {
                gn.e(background, od3Var2, view.getDrawableState());
                return;
            }
            od3 od3Var3 = (od3) this.X;
            if (od3Var3 != null) {
                gn.e(background, od3Var3, view.getDrawableState());
            }
        }
    }

    public b9 j(syc sycVar) {
        r57 r57Var = (r57) this.c;
        yuf yufVarI = a06.I(r57Var, sycVar);
        ope opeVar = (ope) this.X;
        jn jnVar = (jn) opeVar.o;
        int i = jnVar.b + 1;
        jnVar.b = i;
        Object[] objArr = (Object[]) jnVar.c;
        if (i == objArr.length) {
            int i2 = i * 2;
            jnVar.c = Arrays.copyOf(objArr, i2);
            jnVar.o = Arrays.copyOf((int[]) jnVar.o, i2);
        }
        ((Object[]) jnVar.c)[i] = sycVar;
        opeVar.n(yufVarI.a);
        if (opeVar.N() == 4) {
            ope.v(opeVar, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int iOrdinal = yufVarI.ordinal();
        if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3 && ((yuf) this.o) == yufVarI && r57Var.a.f) {
            return this;
        }
        b9 b9Var = new b9((r57) this.c, yufVarI, (ope) this.X, sycVar, (mv0) null);
        return b9Var;
    }

    public boolean k(int i) {
        ArrayList arrayList = (ArrayList) this.X;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            a9 a9Var = (a9) arrayList.get(i2);
            int i3 = a9Var.a;
            if (i3 == 8) {
                if (A(a9Var.d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = a9Var.b;
                int i5 = a9Var.d + i4;
                while (i4 < i5) {
                    if (A(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public void l() {
        ArrayList arrayList = (ArrayList) this.X;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ea6) this.Y).G((a9) arrayList.get(i));
        }
        N(arrayList);
        this.b = 0;
    }

    public void m() {
        l();
        ArrayList arrayList = (ArrayList) this.o;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            a9 a9Var = (a9) arrayList.get(i);
            int i2 = a9Var.a;
            ea6 ea6Var = (ea6) this.Y;
            if (i2 == 1) {
                ea6Var.G(a9Var);
                ea6Var.L(a9Var.b, a9Var.d);
            } else if (i2 == 2) {
                ea6Var.G(a9Var);
                int i3 = a9Var.b;
                int i4 = a9Var.d;
                RecyclerView recyclerView = (RecyclerView) ea6Var.b;
                recyclerView.d0(i3, i4, true);
                recyclerView.z1 = true;
                recyclerView.w1.d += i4;
            } else if (i2 == 4) {
                ea6Var.G(a9Var);
                ea6Var.K(a9Var.b, a9Var.d, a9Var.c);
            } else if (i2 == 8) {
                ea6Var.G(a9Var);
                ea6Var.M(a9Var.b, a9Var.d);
            }
        }
        N(arrayList);
        this.b = 0;
    }

    public boolean n() {
        boolean z;
        boolean z2;
        ope opeVar = (ope) this.X;
        int iT = opeVar.T();
        String str = (String) opeVar.c;
        if (iT == str.length()) {
            ope.v(opeVar, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iT) == '\"') {
            iT++;
            z = true;
        } else {
            z = false;
        }
        int iP = opeVar.P(iT);
        if (iP >= str.length() || iP == -1) {
            ope.v(opeVar, "EOF", 0, null, 6);
            throw null;
        }
        int i = iP + 1;
        int iCharAt = str.charAt(iP) | ' ';
        if (iCharAt == 102) {
            opeVar.j(i, "alse");
            z2 = false;
        } else {
            if (iCharAt != 116) {
                ope.v(opeVar, "Expected valid boolean literal prefix, but had '" + opeVar.q() + '\'', 0, null, 6);
                throw null;
            }
            opeVar.j(i, "rue");
            z2 = true;
        }
        if (z) {
            if (opeVar.b == str.length()) {
                ope.v(opeVar, "EOF", 0, null, 6);
                throw null;
            }
            if (str.charAt(opeVar.b) != '\"') {
                ope.v(opeVar, "Expected closing quotation mark", 0, null, 6);
                throw null;
            }
            opeVar.b++;
        }
        return z2;
    }

    public boolean o(syc sycVar, int i) {
        return n();
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x0126, code lost:
    
        if (r11 == null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0128, code lost:
    
        r0 = r11.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x012c, code lost:
    
        if (r9 >= 64) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x012e, code lost:
    
        r0.a |= 1 << r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0137, code lost:
    
        r1 = (r9 >>> 6) - 1;
        r0 = (long[]) r0.o;
        r0[r1] = r0[r1] | (1 << (r9 & 63));
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0149, code lost:
    
        r11 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int p(defpackage.syc r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 711
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b9.p(syc):int");
    }

    public int q(syc sycVar) {
        return bm3.m(sycVar, (r57) this.c, v(), " at path ".concat(((jn) ((ope) this.X).o).u()));
    }

    public boolean r() {
        y57 y57Var = (y57) this.Z;
        return ((y57Var != null ? y57Var.b : false) || ((ope) this.X).V(true)) ? false : true;
    }

    public Object s(syc sycVar, int i, String str) {
        d0e d0eVar = d0e.a;
        d0e d0eVar2 = d0e.a;
        if (r()) {
            return u(d0eVar);
        }
        return null;
    }

    public Object t(syc sycVar, int i, l77 l77Var, Object obj) {
        boolean z = ((yuf) this.o) == yuf.X && (i & 1) == 0;
        ope opeVar = (ope) this.X;
        if (z) {
            jn jnVar = (jn) opeVar.o;
            int[] iArr = (int[]) jnVar.o;
            int i2 = jnVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) jnVar.c)[i2] = j06.X;
            }
        }
        Object objU = u(l77Var);
        if (z) {
            jn jnVar2 = (jn) opeVar.o;
            int[] iArr2 = (int[]) jnVar2.o;
            int i3 = jnVar2.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                jnVar2.b = i4;
                Object[] objArr = (Object[]) jnVar2.c;
                if (i4 == objArr.length) {
                    int i5 = i4 * 2;
                    jnVar2.c = Arrays.copyOf(objArr, i5);
                    jnVar2.o = Arrays.copyOf((int[]) jnVar2.o, i5);
                }
            }
            Object[] objArr2 = (Object[]) jnVar2.c;
            int i6 = jnVar2.b;
            objArr2[i6] = objU;
            ((int[]) jnVar2.o)[i6] = -2;
        }
        return objU;
    }

    public String toString() {
        switch (this.a) {
            case 4:
                StringBuilder sb = new StringBuilder("ShareData{type=");
                sb.append(this.b);
                sb.append(", images=");
                sb.append((ArrayList) this.o);
                sb.append(", videos=");
                sb.append((ArrayList) this.X);
                sb.append(", text='");
                sb.append((String) this.c);
                sb.append("', shares=null, files=");
                sb.append((ArrayList) this.Y);
                sb.append(", vcard='");
                return wn6.l(sb, (String) this.Z, "'}");
            default:
                return super.toString();
        }
    }

    public Object u(l77 l77Var) {
        try {
            return l77Var.a(this);
        } catch (MissingFieldException e) {
            if (h0e.R(e.getMessage(), "at path", false)) {
                throw e;
            }
            throw new MissingFieldException((ArrayList) e.a, e.getMessage() + " at path: " + ((jn) ((ope) this.X).o).u(), e);
        }
    }

    public String v() {
        boolean z = ((t57) this.Y).c;
        ope opeVar = (ope) this.X;
        return z ? opeVar.r() : opeVar.o();
    }

    public String w(syc sycVar, int i) {
        return v();
    }

    public void x(a9 a9Var) {
        int i;
        int i2 = a9Var.a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iR = R(a9Var.b, i2);
        int i3 = a9Var.b;
        int i4 = a9Var.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + a9Var);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < a9Var.d; i6++) {
            int iR2 = R((i * i6) + a9Var.b, a9Var.a);
            int i7 = a9Var.a;
            if (i7 == 2 ? iR2 != iR : !(i7 == 4 && iR2 == iR + 1)) {
                a9 a9VarH = H(a9Var.c, i7, iR, i5);
                y(a9VarH, i3);
                a9VarH.c = null;
                ((o0b) this.c).g(a9VarH);
                if (a9Var.a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                iR = iR2;
            } else {
                i5++;
            }
        }
        Object obj = a9Var.c;
        a9Var.c = null;
        ((o0b) this.c).g(a9Var);
        if (i5 > 0) {
            a9 a9VarH2 = H(obj, a9Var.a, iR, i5);
            y(a9VarH2, i3);
            a9VarH2.c = null;
            ((o0b) this.c).g(a9VarH2);
        }
    }

    public void y(a9 a9Var, int i) {
        ea6 ea6Var = (ea6) this.Y;
        ea6Var.G(a9Var);
        int i2 = a9Var.a;
        if (i2 != 2) {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            ea6Var.K(i, a9Var.d, a9Var.c);
        } else {
            int i3 = a9Var.d;
            RecyclerView recyclerView = (RecyclerView) ea6Var.b;
            recyclerView.d0(i, i3, true);
            recyclerView.z1 = true;
            recyclerView.w1.d += i3;
        }
    }

    public void z(syc sycVar) {
        r57 r57Var = (r57) this.c;
        if (r57Var.a.b && sycVar.f() == 0) {
            while (p(sycVar) != -1) {
            }
        }
        ope opeVar = (ope) this.X;
        if (opeVar.U() && !r57Var.a.n) {
            gp0.y(opeVar, "");
            throw null;
        }
        opeVar.n(((yuf) this.o).b);
        jn jnVar = (jn) opeVar.o;
        int i = jnVar.b;
        int[] iArr = (int[]) jnVar.o;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            jnVar.b = i - 1;
        }
        int i2 = jnVar.b;
        if (i2 != -1) {
            jnVar.b = i2 - 1;
        }
    }

    public b9(r57 r57Var, yuf yufVar, ope opeVar, syc sycVar, mv0 mv0Var) {
        this.a = 5;
        this.c = r57Var;
        this.o = yufVar;
        this.X = opeVar;
        this.b = -1;
        t57 t57Var = r57Var.a;
        this.Y = t57Var;
        this.Z = t57Var.f ? null : new y57(sycVar);
    }

    public b9(View view) {
        this.a = 1;
        this.b = -1;
        this.c = view;
        this.o = gn.a();
    }

    public b9(String str, int i, n80 n80Var, m80 m80Var, e90 e90Var) {
        this.a = 2;
        kje kjeVar = kje.a;
        this.c = str;
        this.b = i;
        this.o = kjeVar;
        this.X = n80Var;
        this.Y = m80Var;
        this.Z = e90Var;
    }

    public b9(qw9 qw9Var, c1c c1cVar, at0 at0Var, zs0 zs0Var) {
        this.a = 3;
        this.o = qw9Var;
        this.X = c1cVar;
        this.Y = at0Var;
        this.Z = zs0Var;
        this.c = new xw2(at0Var);
    }

    public b9(ea6 ea6Var) {
        this.a = 0;
        this.c = new o0b(30);
        this.o = new ArrayList();
        this.X = new ArrayList();
        this.b = 0;
        this.Y = ea6Var;
        this.Z = new c9(18, this);
    }
}
