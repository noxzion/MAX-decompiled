package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.widget.ImageView;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public class jn implements c6c, jl0, h36 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object o;

    public /* synthetic */ jn(char c, int i) {
        this.a = i;
    }

    public static jn H(char c) {
        return new jn(new u5g(27, new x12(c)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ff, code lost:
    
        if (r6 == 1) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0201, code lost:
    
        if (r6 == 2) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0203, code lost:
    
        r1 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0208, code lost:
    
        r1 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x020b, code lost:
    
        r1 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x020e, code lost:
    
        r3 = new android.graphics.LinearGradient(r12, r26, r25, r24, (int[]) r0.b, (float[]) r0.c, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0225, code lost:
    
        r3 = new android.graphics.SweepGradient(r20, r21, (int[]) r0.b, (float[]) r0.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x023e, code lost:
    
        if (r22 <= 0.0f) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0243, code lost:
    
        if (r6 == 1) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0246, code lost:
    
        if (r6 == 2) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0248, code lost:
    
        r1 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x024b, code lost:
    
        r1 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x024e, code lost:
    
        r1 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0250, code lost:
    
        r3 = new android.graphics.RadialGradient(r20, r21, r22, (int[]) r0.b, (float[]) r0.c, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0270, code lost:
    
        return new defpackage.jn(r3, (android.content.res.ColorStateList) null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0278, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01dd, code lost:
    
        if (r15.size() <= 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01df, code lost:
    
        r0 = new defpackage.b2b(r15, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01e5, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01e6, code lost:
    
        if (r0 == null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01ea, code lost:
    
        if (r18 == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01ec, code lost:
    
        r0 = new defpackage.b2b(r7, r10, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01f2, code lost:
    
        r0 = new defpackage.b2b(r7, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01f8, code lost:
    
        if (r8 == 1) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01fb, code lost:
    
        if (r8 == 2) goto L108;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.jn m(android.content.res.Resources r27, int r28, android.content.res.Resources.Theme r29) {
        /*
            Method dump skipped, instructions count: 671
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn.m(android.content.res.Resources, int, android.content.res.Resources$Theme):jn");
    }

    public void A(yi7 yi7Var, i78 i78Var) {
        Iterator it = ((CopyOnWriteArrayList) this.o).iterator();
        while (it.hasNext()) {
            ze8 ze8Var = (ze8) it.next();
            oze.W(ze8Var.a, new we8(this, ze8Var.b, yi7Var, i78Var, 1));
        }
    }

    public void B(yi7 yi7Var, int i, int i2, xu5 xu5Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        D(yi7Var, new i78(i, i2, xu5Var, i3, obj, oze.h0(j), oze.h0(j2)), iOException, z);
    }

    public void C(yi7 yi7Var, int i, IOException iOException, boolean z) {
        B(yi7Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public void D(yi7 yi7Var, i78 i78Var, IOException iOException, boolean z) {
        Iterator it = ((CopyOnWriteArrayList) this.o).iterator();
        while (it.hasNext()) {
            ze8 ze8Var = (ze8) it.next();
            oze.W(ze8Var.a, new xe8(this, ze8Var.b, yi7Var, i78Var, iOException, z, 1));
        }
    }

    public void E(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        ydc ydcVarD = ydc.D(imageView.getContext(), attributeSet, nwb.AppCompatImageView, i, 0);
        ImageView imageView2 = (ImageView) this.c;
        Context context = imageView2.getContext();
        int[] iArr = nwb.AppCompatImageView;
        WeakHashMap weakHashMap = eaf.a;
        z9f.d(imageView2, context, iArr, attributeSet, (TypedArray) ydcVarD.c, i, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = (TypedArray) ydcVarD.c;
            if (drawable == null && (resourceId = typedArray.getResourceId(nwb.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = am7.n(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                bn4.a(drawable);
            }
            if (typedArray.hasValue(nwb.AppCompatImageView_tint)) {
                xr6.c(imageView, ydcVarD.w(nwb.AppCompatImageView_tint));
            }
            if (typedArray.hasValue(nwb.AppCompatImageView_tintMode)) {
                xr6.d(imageView, bn4.c(typedArray.getInt(nwb.AppCompatImageView_tintMode, -1), null));
            }
            ydcVarD.E();
        } catch (Throwable th) {
            ydcVarD.E();
            throw th;
        }
    }

    public void F(yi7 yi7Var, int i, int i2, xu5 xu5Var, int i3, Object obj, long j, long j2) {
        G(yi7Var, new i78(i, i2, xu5Var, i3, obj, oze.h0(j), oze.h0(j2)));
    }

    public void G(yi7 yi7Var, i78 i78Var) {
        Iterator it = ((CopyOnWriteArrayList) this.o).iterator();
        while (it.hasNext()) {
            ze8 ze8Var = (ze8) it.next();
            oze.W(ze8Var.a, new we8(this, ze8Var.b, yi7Var, i78Var, 0));
        }
    }

    public jn I(Object obj, Object obj2) {
        int i = (this.b + 1) * 2;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, ms6.h(objArr.length, i));
        }
        ete.j(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 * 2;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public synchronized void J(Object obj, Object obj2) {
        Object objRemove = ((LinkedHashMap) this.o).remove(obj);
        this.b -= objRemove == null ? 0 : ((vze) this.c).i(objRemove);
        ((LinkedHashMap) this.o).put(obj, obj2);
        this.b += ((vze) this.c).i(obj2);
    }

    public void K(Map.Entry entry) {
        I(entry.getKey(), entry.getValue());
    }

    public jn L(Iterable iterable) {
        if (iterable instanceof Collection) {
            int size = (((Collection) iterable).size() + this.b) * 2;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, ms6.h(objArr.length, size));
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            K((Map.Entry) it.next());
        }
        return this;
    }

    public synchronized Object M(Object obj) {
        Object objRemove;
        objRemove = ((LinkedHashMap) this.o).remove(obj);
        this.b -= objRemove == null ? 0 : ((vze) this.c).i(objRemove);
        return objRemove;
    }

    public synchronized ArrayList N(x1b x1bVar) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((LinkedHashMap) this.o).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (x1bVar.mo2apply(entry.getKey())) {
                arrayList.add(entry.getValue());
                int i = this.b;
                Object value = entry.getValue();
                this.b = i - (value == null ? 0 : ((vze) this.c).i(value));
                it.remove();
            }
        }
        return arrayList;
    }

    public List O(CharSequence charSequence) {
        charSequence.getClass();
        u5g u5gVar = (u5g) this.o;
        u5gVar.getClass();
        end endVar = new end(u5gVar, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (endVar.hasNext()) {
            arrayList.add((String) endVar.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void P(i78 i78Var) {
        se8 se8Var = (se8) this.c;
        se8Var.getClass();
        Iterator it = ((CopyOnWriteArrayList) this.o).iterator();
        while (it.hasNext()) {
            ze8 ze8Var = (ze8) it.next();
            oze.W(ze8Var.a, new wc3(this, ze8Var.b, se8Var, i78Var, 13));
        }
    }

    @Override // defpackage.h36
    public void a(Object obj) {
        List list = (List) obj;
        cd8 cd8Var = ((md8) this.o).f;
        Handler handler = cd8Var.l;
        int i = this.b;
        ic8 ic8Var = (ic8) this.c;
        oze.W(handler, new zo5(cd8Var, ic8Var, new nx4(this, i, list, ic8Var, 3), 19));
    }

    public boolean b(b1e b1eVar) {
        Object obj;
        Object obj2 = this.c;
        while (true) {
            Object[] objArr = (Object[]) obj2;
            if (objArr == null) {
                return false;
            }
            for (int i = 0; i < 4 && (obj = objArr[i]) != null; i++) {
                if (obj == ap9.a) {
                    b1eVar.b();
                    return true;
                }
                if (obj instanceof yo9) {
                    b1eVar.onError(((yo9) obj).a);
                    return true;
                }
                if (obj instanceof zo9) {
                    b1eVar.e(((zo9) obj).a);
                } else {
                    b1eVar.c(obj);
                }
            }
            obj2 = objArr[4];
        }
    }

    public void d(Object obj) {
        int i = this.b;
        if (i == 4) {
            Object[] objArr = new Object[5];
            ((Object[]) this.o)[4] = objArr;
            this.o = objArr;
            i = 0;
        }
        ((Object[]) this.o)[i] = obj;
        this.b = i + 1;
    }

    @Override // defpackage.h36
    public void e(Throwable th) {
    }

    public void f(int i, int i2) {
        int i3 = (i2 << 16) + i;
        boolean z = this.b != i3;
        this.b = i3;
        for (int i4 = 0; i4 < rn0.z; i4++) {
            Bitmap[] bitmapArr = (Bitmap[]) this.o;
            if (z || bitmapArr[i4] == null) {
                Bitmap bitmap = bitmapArr[i4];
                if (bitmap != null) {
                    ((ScheduledExecutorService) ((r7e) ez3.e.f.b).getValue()).execute(new b(16, bitmap));
                }
                bitmapArr[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            ls6[] ls6VarArr = (ls6[]) this.c;
            if (ls6VarArr[i4] == null) {
                ls6 ls6Var = new ls6();
                ls6Var.a = new byte[i2 * i * 2];
                ls6VarArr[i4] = ls6Var;
            }
        }
    }

    @Override // defpackage.jl0
    public il0 g(q74 q74Var, long j) throws EOFException, InterruptedIOException {
        long j2 = q74Var.o;
        long jP = p(q74Var);
        long jS = q74Var.s();
        q74Var.b(Math.max(6, ((ti5) this.c).d), false);
        long jP2 = p(q74Var);
        return (jP > j || jP2 <= j) ? jP2 <= j ? new il0(-2, jP2, q74Var.s()) : new il0(-1, jP, j2) : new il0(0, -9223372036854775807L, jS);
    }

    public void h() {
        od3 od3Var;
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            bn4.a(drawable);
        }
        if (drawable == null || (od3Var = (od3) this.o) == null) {
            return;
        }
        gn.e(drawable, od3Var, imageView.getDrawableState());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.c6c
    public boolean i(UnsatisfiedLinkError unsatisfiedLinkError, ild[] ildVarArr) {
        int i;
        Context context = (Context) this.c;
        String str = context.getApplicationInfo().sourceDir;
        boolean zExists = new File(str).exists();
        og0 og0Var = (og0) this.o;
        if (!zExists || !og0Var.z(str)) {
            int i2 = this.b;
            synchronized (og0Var) {
                i = og0Var.b;
            }
            return i2 != i;
        }
        for (int i3 = 0; i3 < ildVarArr.length; i3++) {
            Object[] objArr = ildVarArr[i3];
            if (objArr instanceof b6c) {
                ildVarArr[i3] = ((b6c) objArr).a(context);
            }
        }
        return true;
    }

    public gb0 j() {
        String str = ((Long) this.o) == null ? " tokenExpirationTimestamp" : "";
        if (str.isEmpty()) {
            return new gb0(((Long) this.o).longValue(), (String) this.c, this.b);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public zs6 k() {
        j8c j8cVar;
        ys6 ys6Var = (ys6) this.o;
        if (ys6Var != null) {
            throw ys6Var.a();
        }
        int i = this.b;
        Object[] objArrCopyOf = (Object[]) this.c;
        if (i == 0) {
            j8cVar = j8c.w0;
        } else if (i == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            j8cVar = new j8c(null, objArrCopyOf, 1);
        } else {
            a06.n(i, objArrCopyOf.length >> 1);
            Object objJ = j8c.j(objArrCopyOf, i, gt6.h(i), 0);
            if (objJ instanceof Object[]) {
                Object[] objArr = (Object[]) objJ;
                this.o = (ys6) objArr[2];
                Object obj = objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue * 2);
                objJ = obj;
                i = iIntValue;
            }
            j8cVar = new j8c(objJ, objArrCopyOf, i);
        }
        ys6 ys6Var2 = (ys6) this.o;
        if (ys6Var2 == null) {
            return j8cVar;
        }
        throw ys6Var2.a();
    }

    public e64 l(lj7 lj7Var, ey3 ey3Var, j8e j8eVar, int i, int[] iArr, g55 g55Var, int i2, long j, boolean z, ArrayList arrayList, wya wyaVar, cqe cqeVar) {
        qz3 qz3VarA = ((nz3) this.c).a();
        if (cqeVar != null) {
            qz3VarA.H(cqeVar);
        }
        return new e64((a84) this.o, lj7Var, ey3Var, j8eVar, i, iArr, g55Var, i2, qz3VarA, j, this.b, z, arrayList, wyaVar);
    }

    public void n(int i, xu5 xu5Var, int i2, Object obj, long j) {
        o(new i78(1, i, xu5Var, i2, obj, oze.h0(j), -9223372036854775807L));
    }

    public void o(i78 i78Var) {
        Iterator it = ((CopyOnWriteArrayList) this.o).iterator();
        while (it.hasNext()) {
            ze8 ze8Var = (ze8) it.next();
            oze.W(ze8Var.a, new px4(this, ze8Var.b, i78Var, 18));
        }
    }

    public long p(q74 q74Var) throws EOFException, InterruptedIOException {
        long j;
        le4 le4Var;
        ti5 ti5Var;
        boolean zI;
        int iD;
        while (true) {
            long jS = q74Var.s();
            j = q74Var.c;
            long j2 = j - 6;
            le4Var = (le4) this.o;
            ti5Var = (ti5) this.c;
            if (jS >= j2) {
                break;
            }
            long jS2 = q74Var.s();
            byte[] bArr = new byte[2];
            q74Var.r(bArr, 0, 2, false);
            int i = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
            int i2 = this.b;
            if (i != i2) {
                q74Var.Y = 0;
                q74Var.b((int) (jS2 - q74Var.o), false);
                zI = false;
            } else {
                yze yzeVar = new yze(16);
                System.arraycopy(bArr, 0, yzeVar.a, 0, 2);
                byte[] bArr2 = yzeVar.a;
                int i3 = 0;
                for (int i4 = 2; i3 < 14 && (iD = q74Var.d(i4 + i3, bArr2, 14 - i3)) != -1; i4 = 2) {
                    i3 += iD;
                }
                yzeVar.G(i3);
                q74Var.Y = 0;
                q74Var.b((int) (jS2 - q74Var.o), false);
                zI = z3d.i(yzeVar, ti5Var, i2, le4Var);
            }
            if (zI) {
                break;
            }
            q74Var.b(1, false);
        }
        if (q74Var.s() < j - 6) {
            return le4Var.a;
        }
        q74Var.b((int) (j - q74Var.s()), false);
        return ti5Var.k;
    }

    public void q(er erVar) {
        Object obj;
        for (Object[] objArr = (Object[]) this.c; objArr != null; objArr = objArr[4]) {
            for (int i = 0; i < 4 && (obj = objArr[i]) != null; i++) {
                if (erVar.test(obj)) {
                    return;
                }
            }
        }
    }

    public void r(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        ((String) this.o).concat(str);
    }

    public Object s(int i) {
        SparseArray sparseArray;
        SparseArray sparseArray2;
        switch (this.a) {
            case 18:
                if (this.b == -1) {
                    this.b = 0;
                }
                while (true) {
                    int i2 = this.b;
                    sparseArray = (SparseArray) this.c;
                    if (i2 > 0 && i < sparseArray.keyAt(i2)) {
                        this.b--;
                    }
                }
                while (this.b < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.b + 1)) {
                    this.b++;
                }
                return sparseArray.valueAt(this.b);
            default:
                if (this.b == -1) {
                    this.b = 0;
                }
                while (true) {
                    int i3 = this.b;
                    sparseArray2 = (SparseArray) this.c;
                    if (i3 > 0 && i < sparseArray2.keyAt(i3)) {
                        this.b--;
                    }
                }
                while (this.b < sparseArray2.size() - 1 && i >= sparseArray2.keyAt(this.b + 1)) {
                    this.b++;
                }
                return sparseArray2.valueAt(this.b);
        }
    }

    public synchronized int t() {
        return ((LinkedHashMap) this.o).size();
    }

    public String toString() {
        switch (this.a) {
            case 13:
                return u();
            case 21:
                StringBuilder sb = new StringBuilder();
                if (((vhb) this.c) == vhb.HTTP_1_0) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.b);
                sb.append(' ');
                sb.append((String) this.o);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public String u() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.c)[i2];
            if (obj instanceof syc) {
                syc sycVar = (syc) obj;
                if (!hhd.f(sycVar.e(), t0e.g)) {
                    int i3 = ((int[]) this.o)[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(sycVar.g(i3));
                    }
                } else if (((int[]) this.o)[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.o)[i2]);
                    sb.append("]");
                }
            } else if (obj != j06.X) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public synchronized int v() {
        return this.b;
    }

    public boolean w() {
        ColorStateList colorStateList;
        return ((Shader) this.c) == null && (colorStateList = (ColorStateList) this.o) != null && colorStateList.isStateful();
    }

    public void x(yi7 yi7Var, int i, int i2, xu5 xu5Var, int i3, Object obj, long j, long j2) {
        y(yi7Var, new i78(i, i2, xu5Var, i3, obj, oze.h0(j), oze.h0(j2)));
    }

    public void y(yi7 yi7Var, i78 i78Var) {
        Iterator it = ((CopyOnWriteArrayList) this.o).iterator();
        while (it.hasNext()) {
            ze8 ze8Var = (ze8) it.next();
            oze.W(ze8Var.a, new we8(this, ze8Var.b, yi7Var, i78Var, 2));
        }
    }

    public void z(yi7 yi7Var, int i, int i2, xu5 xu5Var, int i3, Object obj, long j, long j2) {
        A(yi7Var, new i78(i, i2, xu5Var, i3, obj, oze.h0(j), oze.h0(j2)));
    }

    public /* synthetic */ jn(int i, int i2, Object obj, String str) {
        this.a = i2;
        this.c = obj;
        this.b = i;
        this.o = str;
    }

    public jn(String str, String[] strArr) {
        String string;
        this.a = 14;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (String str2 : strArr) {
                if (sb.length() > 1) {
                    sb.append(",");
                }
                sb.append(str2);
            }
            sb.append("] ");
            string = sb.toString();
        }
        this.o = string;
        this.c = str;
        a24.i(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        int i = 2;
        while (i <= 7 && !Log.isLoggable((String) this.c, i)) {
            i++;
        }
        this.b = i;
    }

    public jn(Context context) {
        this.a = 9;
        this.o = new GestureDetector(context, new tz(6, this));
    }

    public jn(Context context, og0 og0Var) {
        int i;
        this.a = 8;
        this.c = context;
        this.o = og0Var;
        synchronized (og0Var) {
            i = og0Var.b;
        }
        this.b = i;
    }

    public jn(otf otfVar) {
        this.a = 5;
        this.o = new LinkedHashMap();
        this.b = 0;
        this.c = otfVar;
    }

    public jn(int i, byte b) {
        this.a = i;
        switch (i) {
            case 3:
                int i2 = rn0.z;
                this.c = new ls6[i2];
                this.o = new Bitmap[i2];
                break;
            default:
                Object[] objArr = new Object[5];
                this.c = objArr;
                this.o = objArr;
                break;
        }
    }

    public jn(ImageView imageView) {
        this.a = 0;
        this.b = 0;
        this.c = imageView;
    }

    public jn(lpa lpaVar) {
        this.a = 18;
        this.c = new SparseArray();
        this.o = lpaVar;
        this.b = -1;
    }

    public jn(lpa lpaVar, byte b) {
        this.a = 19;
        this.c = new SparseArray();
        this.o = lpaVar;
        this.b = -1;
    }

    public jn(Shader shader, ColorStateList colorStateList, int i) {
        this.a = 4;
        this.c = shader;
        this.o = colorStateList;
        this.b = i;
    }

    public jn(ti5 ti5Var, int i) {
        this.a = 10;
        this.c = ti5Var;
        this.b = i;
        this.o = new le4();
    }

    public jn(nz3 nz3Var) {
        this.a = 6;
        this.o = qt0.y0;
        this.c = nz3Var;
        this.b = 1;
    }

    public jn(u5g u5gVar) {
        this.a = 20;
        this.o = u5gVar;
        this.c = y12.b;
        this.b = Integer.MAX_VALUE;
    }

    public jn(CopyOnWriteArrayList copyOnWriteArrayList, int i, se8 se8Var) {
        this.a = 17;
        this.o = copyOnWriteArrayList;
        this.b = i;
        this.c = se8Var;
    }

    public jn(int i) {
        this.a = 12;
        this.c = new Object[i * 2];
        this.b = 0;
    }

    public jn(md8 md8Var, ic8 ic8Var, int i) {
        this.a = 16;
        this.o = md8Var;
        this.c = ic8Var;
        this.b = i;
    }

    public jn(int i, List list, bz5 bz5Var) {
        this.a = 7;
        this.b = i;
        this.c = list;
        this.o = bz5Var;
    }
}
