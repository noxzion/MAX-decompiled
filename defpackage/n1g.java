package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.ScopeCoroutine;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class n1g {
    public static fte b;
    public static final x3a c = new x3a(28, "HEAP_DUMP");
    public static final byte[] d = {112, 114, 111, 0};
    public static final byte[] e = {112, 114, 109, 0};
    public final /* synthetic */ int a;

    public /* synthetic */ n1g(int i) {
        this.a = i;
    }

    public static final boolean A(ou3 ou3Var) {
        g37 g37Var = (g37) ou3Var.getCoroutineContext().get(xhd.c);
        if (g37Var != null) {
            return g37Var.isActive();
        }
        return true;
    }

    public static final boolean B(xm8 xm8Var) {
        vo8 vo8Var = xm8Var.a;
        o00 o00VarD = vo8Var.d();
        boolean z = o00VarD == null || o00VarD.b();
        if (o00VarD == null) {
            return true;
        }
        if (z) {
            List list = o00VarD.f;
            if (list.size() == 1) {
                long j = vo8Var.Y;
                Long l = (Long) list.get(0);
                if (l != null && j == l.longValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void C(View view, int i, int i2, int i3, int i4) {
        View view2 = (View) view.getParent();
        if (xy6.w(view)) {
            view.layout(view2.getMeasuredWidth() - i3, i2, view2.getMeasuredWidth() - i, i4);
        } else {
            view.layout(i, i2, i3, i4);
        }
    }

    public static /* synthetic */ void D(View view, int i, int i2, int i3, int i4) {
        int measuredWidth = view.getMeasuredWidth() + i;
        if ((i4 & 8) != 0) {
            i3 = view.getMeasuredHeight() + i2;
        }
        C(view, i, i2, measuredWidth, i3);
    }

    public static void E(ByteBuffer byteBuffer, h50 h50Var, ByteBuffer byteBuffer2, h50 h50Var2, j12 j12Var, int i, boolean z, boolean z2) {
        h50 h50Var3;
        boolean z3;
        if (h50Var.c == 2) {
            h50Var3 = h50Var2;
            z3 = true;
        } else {
            h50Var3 = h50Var2;
            z3 = false;
        }
        boolean z4 = h50Var3.c == 2;
        int i2 = j12Var.a;
        float[] fArr = new float[i2];
        int i3 = j12Var.b;
        float[] fArr2 = new float[i3];
        for (int i4 = 0; i4 < i; i4++) {
            if (z) {
                int iPosition = byteBuffer2.position();
                for (int i5 = 0; i5 < i3; i5++) {
                    fArr2[i5] = t(byteBuffer2, z4, z4);
                }
                byteBuffer2.position(iPosition);
            }
            for (int i6 = 0; i6 < i2; i6++) {
                fArr[i6] = t(byteBuffer, z3, z4);
            }
            for (int i7 = 0; i7 < i3; i7++) {
                for (int i8 = 0; i8 < i2; i8++) {
                    fArr2[i7] = (j12Var.c[(i8 * i3) + i7] * fArr[i8]) + fArr2[i7];
                }
                if (z4) {
                    byteBuffer2.putShort((short) oze.i(fArr2[i7], -32768.0f, 32767.0f));
                } else {
                    byteBuffer2.putFloat(z2 ? oze.i(fArr2[i7], -1.0f, 1.0f) : fArr2[i7]);
                }
                fArr2[i7] = 0.0f;
            }
        }
    }

    public static MappedByteBuffer F(Context context, Uri uri) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0173 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.vr8 G(defpackage.ws8 r14) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n1g.G(ws8):vr8");
    }

    public static final ContextScope M(ou3 ou3Var, hu3 hu3Var) {
        return new ContextScope(ou3Var.getCoroutineContext().plus(hu3Var));
    }

    public static int[] N(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int iA = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iA += (int) am7.A(byteArrayInputStream, 2);
            iArr[i2] = iA;
        }
        return iArr;
    }

    public static bg4[] O(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, bg4[] bg4VarArr) throws IOException {
        byte[] bArr3 = r1g.i;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, r1g.j)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iA = (int) am7.A(fileInputStream, 2);
            byte[] bArrZ = am7.z(fileInputStream, (int) am7.A(fileInputStream, 4), (int) am7.A(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrZ);
            try {
                bg4[] bg4VarArrQ = Q(byteArrayInputStream, bArr2, iA, bg4VarArr);
                byteArrayInputStream.close();
                return bg4VarArrQ;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(r1g.d, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iA2 = (int) am7.A(fileInputStream, 1);
        byte[] bArrZ2 = am7.z(fileInputStream, (int) am7.A(fileInputStream, 4), (int) am7.A(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrZ2);
        try {
            bg4[] bg4VarArrP = P(byteArrayInputStream2, iA2, bg4VarArr);
            byteArrayInputStream2.close();
            return bg4VarArrP;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static bg4[] P(ByteArrayInputStream byteArrayInputStream, int i, bg4[] bg4VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new bg4[0];
        }
        if (i != bg4VarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iA = (int) am7.A(byteArrayInputStream, 2);
            iArr[i2] = (int) am7.A(byteArrayInputStream, 2);
            strArr[i2] = new String(am7.y(byteArrayInputStream, iA), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            bg4 bg4Var = bg4VarArr[i3];
            if (!bg4Var.b.equals(strArr[i3])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            bg4Var.e = i4;
            bg4Var.h = N(byteArrayInputStream, i4);
        }
        return bg4VarArr;
    }

    public static bg4[] Q(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, bg4[] bg4VarArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new bg4[0];
        }
        if (i != bg4VarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            am7.A(byteArrayInputStream, 2);
            String str = new String(am7.y(byteArrayInputStream, (int) am7.A(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jA = am7.A(byteArrayInputStream, 4);
            int iA = (int) am7.A(byteArrayInputStream, 2);
            bg4 bg4Var = null;
            if (bg4VarArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                int i3 = 0;
                while (true) {
                    if (i3 >= bg4VarArr.length) {
                        break;
                    }
                    if (bg4VarArr[i3].b.equals(strSubstring)) {
                        bg4Var = bg4VarArr[i3];
                        break;
                    }
                    i3++;
                }
            }
            if (bg4Var == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            bg4Var.d = jA;
            int[] iArrN = N(byteArrayInputStream, iA);
            if (Arrays.equals(bArr, r1g.h)) {
                bg4Var.e = iA;
                bg4Var.h = iArrN;
            }
        }
        return bg4VarArr;
    }

    public static bg4[] R(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, r1g.e)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iA = (int) am7.A(fileInputStream, 1);
        byte[] bArrZ = am7.z(fileInputStream, (int) am7.A(fileInputStream, 4), (int) am7.A(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrZ);
        try {
            bg4[] bg4VarArrT = T(byteArrayInputStream, str, iA);
            byteArrayInputStream.close();
            return bg4VarArrT;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static final String S(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i = reader.read(cArr);
        while (i >= 0) {
            stringWriter.write(cArr, 0, i);
            i = reader.read(cArr);
        }
        return stringWriter.toString();
    }

    public static bg4[] T(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new bg4[0];
        }
        bg4[] bg4VarArr = new bg4[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iA = (int) am7.A(byteArrayInputStream, 2);
            int iA2 = (int) am7.A(byteArrayInputStream, 2);
            bg4VarArr[i2] = new bg4(str, new String(am7.y(byteArrayInputStream, iA), StandardCharsets.UTF_8), am7.A(byteArrayInputStream, 4), iA2, (int) am7.A(byteArrayInputStream, 4), (int) am7.A(byteArrayInputStream, 4), new int[iA2], new TreeMap());
        }
        for (int i3 = 0; i3 < i; i3++) {
            bg4 bg4Var = bg4VarArr[i3];
            int iAvailable = byteArrayInputStream.available() - bg4Var.f;
            int iA3 = 0;
            while (true) {
                int iAvailable2 = byteArrayInputStream.available();
                treeMap = bg4Var.i;
                if (iAvailable2 <= iAvailable) {
                    break;
                }
                iA3 += (int) am7.A(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iA3), 1);
                for (int iA4 = (int) am7.A(byteArrayInputStream, 2); iA4 > 0; iA4--) {
                    am7.A(byteArrayInputStream, 2);
                    int iA5 = (int) am7.A(byteArrayInputStream, 1);
                    if (iA5 != 6 && iA5 != 7) {
                        while (iA5 > 0) {
                            am7.A(byteArrayInputStream, 1);
                            for (int iA6 = (int) am7.A(byteArrayInputStream, 1); iA6 > 0; iA6--) {
                                am7.A(byteArrayInputStream, 2);
                            }
                            iA5--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != iAvailable) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            bg4Var.h = N(byteArrayInputStream, bg4Var.e);
            int i4 = bg4Var.g;
            BitSet bitSetValueOf = BitSet.valueOf(am7.y(byteArrayInputStream, (((i4 * 2) + 7) & (-8)) / 8));
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = bitSetValueOf.get(i5) ? 2 : 0;
                if (bitSetValueOf.get(i5 + i4)) {
                    i6 |= 4;
                }
                if (i6 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i5));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i5), Integer.valueOf(i6 | num.intValue()));
                }
            }
        }
        return bg4VarArr;
    }

    public static final int U(cvc cvcVar, int i) {
        int i2;
        int i3 = i + 1;
        int length = cvcVar.X.length - 1;
        int i4 = 0;
        while (true) {
            if (i4 <= length) {
                i2 = (i4 + length) >>> 1;
                int i5 = cvcVar.Y[i2];
                if (i5 >= i3) {
                    if (i5 <= i3) {
                        break;
                    }
                    length = i2 - 1;
                } else {
                    i4 = i2 + 1;
                }
            } else {
                i2 = (-i4) - 1;
                break;
            }
        }
        return i2 >= 0 ? i2 : ~i2;
    }

    public static final djc Z(pj5 pj5Var, long j) {
        l7c l7cVar = new l7c();
        h37 h37VarA = lp.a();
        h37VarA.H();
        l7cVar.a = h37VarA;
        return new djc(new erd(new gl5(pj5Var, new pf0(l7cVar, (Continuation) null, 15)), l7cVar, j, null));
    }

    public static final ContextScope a(hu3 hu3Var) {
        if (hu3Var.get(xhd.c) == null) {
            hu3Var = hu3Var.plus(lp.a());
        }
        return new ContextScope(hu3Var);
    }

    /* JADX WARN: Finally extract failed */
    public static boolean a0(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, bg4[] bg4VarArr) throws IOException {
        long j;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = r1g.d;
        int i = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = r1g.e;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrG = g(bg4VarArr, bArr3);
                am7.G(byteArrayOutputStream, bg4VarArr.length, 1);
                am7.G(byteArrayOutputStream, bArrG.length, 4);
                byte[] bArrG2 = am7.g(bArrG);
                am7.G(byteArrayOutputStream, bArrG2.length, 4);
                byteArrayOutputStream.write(bArrG2);
                return true;
            }
            byte[] bArr4 = r1g.g;
            if (Arrays.equals(bArr, bArr4)) {
                am7.G(byteArrayOutputStream, bg4VarArr.length, 1);
                for (bg4 bg4Var : bg4VarArr) {
                    int size = bg4Var.i.size() * 4;
                    String strL = l(bg4Var.a, bg4Var.b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    am7.H(strL.getBytes(charset).length, byteArrayOutputStream);
                    am7.H(bg4Var.h.length, byteArrayOutputStream);
                    am7.G(byteArrayOutputStream, size, 4);
                    am7.G(byteArrayOutputStream, bg4Var.c, 4);
                    byteArrayOutputStream.write(strL.getBytes(charset));
                    Iterator it = bg4Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        am7.H(((Integer) it.next()).intValue(), byteArrayOutputStream);
                        am7.H(0, byteArrayOutputStream);
                    }
                    for (int i2 : bg4Var.h) {
                        am7.H(i2, byteArrayOutputStream);
                    }
                }
                return true;
            }
            byte[] bArr5 = r1g.f;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrG3 = g(bg4VarArr, bArr5);
                am7.G(byteArrayOutputStream, bg4VarArr.length, 1);
                am7.G(byteArrayOutputStream, bArrG3.length, 4);
                byte[] bArrG4 = am7.g(bArrG3);
                am7.G(byteArrayOutputStream, bArrG4.length, 4);
                byteArrayOutputStream.write(bArrG4);
                return true;
            }
            byte[] bArr6 = r1g.h;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            am7.H(bg4VarArr.length, byteArrayOutputStream);
            for (bg4 bg4Var2 : bg4VarArr) {
                String strL2 = l(bg4Var2.a, bg4Var2.b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                am7.H(strL2.getBytes(charset2).length, byteArrayOutputStream);
                TreeMap treeMap = bg4Var2.i;
                am7.H(treeMap.size(), byteArrayOutputStream);
                am7.H(bg4Var2.h.length, byteArrayOutputStream);
                am7.G(byteArrayOutputStream, bg4Var2.c, 4);
                byteArrayOutputStream.write(strL2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    am7.H(((Integer) it2.next()).intValue(), byteArrayOutputStream);
                }
                for (int i3 : bg4Var2.h) {
                    am7.H(i3, byteArrayOutputStream);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            am7.H(bg4VarArr.length, byteArrayOutputStream2);
            int i4 = 2;
            int i5 = 2;
            for (bg4 bg4Var3 : bg4VarArr) {
                am7.G(byteArrayOutputStream2, bg4Var3.c, 4);
                am7.G(byteArrayOutputStream2, bg4Var3.d, 4);
                am7.G(byteArrayOutputStream2, bg4Var3.g, 4);
                String strL3 = l(bg4Var3.a, bg4Var3.b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strL3.getBytes(charset3).length;
                am7.H(length2, byteArrayOutputStream2);
                i5 = i5 + 14 + length2;
                byteArrayOutputStream2.write(strL3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            wuf wufVar = new wuf(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(wufVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            int i7 = 0;
            while (i6 < bg4VarArr.length) {
                try {
                    bg4 bg4Var4 = bg4VarArr[i6];
                    am7.H(i6, byteArrayOutputStream3);
                    am7.H(bg4Var4.e, byteArrayOutputStream3);
                    i7 = i7 + 4 + (bg4Var4.e * 2);
                    int[] iArr = bg4Var4.h;
                    int length3 = iArr.length;
                    int i8 = i;
                    while (i < length3) {
                        int i9 = iArr[i];
                        am7.H(i9 - i8, byteArrayOutputStream3);
                        i++;
                        i8 = i9;
                    }
                    i6++;
                    i = 0;
                } catch (Throwable th) {
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            wuf wufVar2 = new wuf(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(wufVar2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i10 = 0;
            int i11 = 0;
            while (i10 < bg4VarArr.length) {
                try {
                    bg4 bg4Var5 = bg4VarArr[i10];
                    Iterator it3 = bg4Var5.i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        e0(byteArrayOutputStream4, bg4Var5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            f0(byteArrayOutputStream4, bg4Var5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            am7.H(i10, byteArrayOutputStream3);
                            int length4 = byteArray3.length + i4 + byteArray4.length;
                            int i12 = i11 + 6;
                            ArrayList arrayList4 = arrayList3;
                            am7.G(byteArrayOutputStream3, length4, 4);
                            am7.H(iIntValue, byteArrayOutputStream3);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i11 = i12 + length4;
                            i10++;
                            arrayList3 = arrayList4;
                            i4 = 2;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i11 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i11 + ", does not match actual size " + byteArray5.length);
            }
            wuf wufVar3 = new wuf(4, byteArray5, true);
            byteArrayOutputStream3.close();
            arrayList2.add(wufVar3);
            long j2 = 4;
            long size2 = j2 + j2 + 4 + (arrayList2.size() * 16);
            am7.G(byteArrayOutputStream, arrayList2.size(), 4);
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                wuf wufVar4 = (wuf) arrayList2.get(i13);
                int i14 = wufVar4.a;
                if (i14 == 1) {
                    j = 0;
                } else if (i14 == 2) {
                    j = 1;
                } else if (i14 == 3) {
                    j = 2;
                } else if (i14 == 4) {
                    j = 3;
                } else {
                    if (i14 != 5) {
                        throw null;
                    }
                    j = 4;
                }
                am7.G(byteArrayOutputStream, j, 4);
                am7.G(byteArrayOutputStream, size2, 4);
                boolean z = wufVar4.c;
                byte[] bArr7 = wufVar4.b;
                if (z) {
                    long length5 = bArr7.length;
                    byte[] bArrG5 = am7.g(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrG5);
                    am7.G(byteArrayOutputStream, bArrG5.length, 4);
                    am7.G(byteArrayOutputStream, length5, 4);
                    length = bArrG5.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    am7.G(byteArrayOutputStream, bArr7.length, 4);
                    am7.G(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i13++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i15));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    public static boolean b(h50 h50Var) {
        if (h50Var.a == -1 || h50Var.b == -1) {
            return false;
        }
        int i = h50Var.c;
        return i == 2 || i == 4;
    }

    public static final void b0(bve bveVar) {
        bveVar.e(zr8.class, new n5b(5));
        bveVar.e(hzb.class, new n5b(6));
    }

    public static final void c(ou3 ou3Var, CancellationException cancellationException) {
        g37 g37Var = (g37) ou3Var.getCoroutineContext().get(xhd.c);
        if (g37Var != null) {
            g37Var.cancel(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + ou3Var).toString());
        }
    }

    public static final int c0(int i, float f) {
        return Color.argb(a24.X(f * 255.0f), Color.red(i), Color.green(i), Color.blue(i));
    }

    public static void d0(ByteArrayOutputStream byteArrayOutputStream, bg4 bg4Var, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        am7.H(str.getBytes(charset).length, byteArrayOutputStream);
        am7.H(bg4Var.e, byteArrayOutputStream);
        am7.G(byteArrayOutputStream, bg4Var.f, 4);
        am7.G(byteArrayOutputStream, bg4Var.c, 4);
        am7.G(byteArrayOutputStream, bg4Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void e0(ByteArrayOutputStream byteArrayOutputStream, bg4 bg4Var) throws IOException {
        byte[] bArr = new byte[(((bg4Var.g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : bg4Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i = iIntValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i2 = iIntValue + bg4Var.g;
                int i3 = i2 / 8;
                bArr[i3] = (byte) ((1 << (i2 % 8)) | bArr[i3]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static final Object f(i26 i26Var, Continuation continuation) {
        ScopeCoroutine scopeCoroutine = new ScopeCoroutine(continuation.getContext(), continuation);
        return h2g.D(scopeCoroutine, scopeCoroutine, i26Var);
    }

    public static void f0(ByteArrayOutputStream byteArrayOutputStream, bg4 bg4Var) throws IOException {
        int i = 0;
        for (Map.Entry entry : bg4Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                am7.H(iIntValue - i, byteArrayOutputStream);
                am7.H(0, byteArrayOutputStream);
                i = iIntValue;
            }
        }
    }

    public static byte[] g(bg4[] bg4VarArr, byte[] bArr) throws IOException {
        int length = 0;
        for (bg4 bg4Var : bg4VarArr) {
            length += ((((bg4Var.g * 2) + 7) & (-8)) / 8) + (bg4Var.e * 2) + l(bg4Var.a, bg4Var.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + bg4Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, r1g.f)) {
            for (bg4 bg4Var2 : bg4VarArr) {
                d0(byteArrayOutputStream, bg4Var2, l(bg4Var2.a, bg4Var2.b, bArr));
                f0(byteArrayOutputStream, bg4Var2);
                int[] iArr = bg4Var2.h;
                int length2 = iArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length2) {
                    int i3 = iArr[i];
                    am7.H(i3 - i2, byteArrayOutputStream);
                    i++;
                    i2 = i3;
                }
                e0(byteArrayOutputStream, bg4Var2);
            }
        } else {
            for (bg4 bg4Var3 : bg4VarArr) {
                d0(byteArrayOutputStream, bg4Var3, l(bg4Var3.a, bg4Var3.b, bArr));
            }
            for (bg4 bg4Var4 : bg4VarArr) {
                f0(byteArrayOutputStream, bg4Var4);
                int[] iArr2 = bg4Var4.h;
                int length3 = iArr2.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length3) {
                    int i6 = iArr2[i4];
                    am7.H(i6 - i5, byteArrayOutputStream);
                    i4++;
                    i5 = i6;
                }
                e0(byteArrayOutputStream, bg4Var4);
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static void h(String str, String str2, Object obj) {
        if (Log.isLoggable("TRuntime.".concat(str), 3)) {
            String.format(str2, obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int i(defpackage.rfc r17, defpackage.hbc r18, defpackage.ax4 r19, int r20) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n1g.i(rfc, hbc, ax4, int):int");
    }

    public static final void k(ou3 ou3Var) {
        lp.m(ou3Var.getCoroutineContext());
    }

    public static String l(String str, String str2, byte[] bArr) {
        byte[] bArr2 = r1g.h;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = r1g.g;
        String str3 = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            return "!".equals(str3) ? str2.replace(":", "!") : ":".equals(str3) ? str2.replace("!", ":") : str2;
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return "!".equals(str3) ? str2.replace(":", "!") : ":".equals(str3) ? str2.replace("!", ":") : str2;
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return wn6.l(hr1.l(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
    }

    public static final Boolean n(JSONObject jSONObject, String str) {
        if (jSONObject.has(str)) {
            return Boolean.valueOf(jSONObject.getBoolean(str));
        }
        return null;
    }

    public static final PackageInfo s(PackageManager packageManager, String str) {
        return Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(0)) : packageManager.getPackageInfo(str, 0);
    }

    public static float t(ByteBuffer byteBuffer, boolean z, boolean z2) {
        if (z2) {
            if (z) {
                return byteBuffer.getShort();
            }
            float f = byteBuffer.getFloat();
            return oze.i(f * (f < 0.0f ? 32768 : 32767), -32768.0f, 32767.0f);
        }
        if (!z) {
            return byteBuffer.getFloat();
        }
        short s = byteBuffer.getShort();
        return s / (s < 0 ? 32768 : 32767);
    }

    public static String v(String str) {
        return "TRuntime.".concat(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int x(java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n1g.x(java.lang.String):int");
    }

    public static int y(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        if (lastPathSegment.endsWith(".avi")) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(".webp")) {
            return 18;
        }
        if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            return 19;
        }
        if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
            return 20;
        }
        return lastPathSegment.endsWith(".avif") ? 21 : -1;
    }

    public abstract void H();

    public void I() {
    }

    public abstract boolean J(int i, KeyEvent keyEvent);

    public boolean K(KeyEvent keyEvent) {
        return false;
    }

    public boolean L() {
        return false;
    }

    public abstract void V(boolean z);

    public abstract void W(boolean z);

    public abstract void X(CharSequence charSequence);

    public n7 Y(b2b b2bVar) {
        return null;
    }

    public boolean d() {
        return false;
    }

    public abstract boolean e();

    public abstract void j(boolean z);

    public abstract int m(View view, int i, int i2);

    public yb6 o() {
        return new yb6();
    }

    public abstract String p();

    public abstract int q();

    public abstract int r(View view, int i);

    public String toString() {
        switch (this.a) {
            case 10:
                return "Alignment:" + p();
            default:
                return super.toString();
        }
    }

    public int u(int i, int i2) {
        return i;
    }

    public abstract Context w();

    public boolean z() {
        return false;
    }
}
