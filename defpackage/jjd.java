package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.Size;
import android.util.SizeF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.media3.common.ParserException;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import org.msgpack.core.MessageIntegerOverflowException;
import org.msgpack.core.buffer.OutputStreamBufferOutput;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes.dex */
public final class jjd implements ljd {
    public static boolean b;
    public static final int[] c = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] d = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] e = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    public static final dr9 f = new dr9(13);
    public static final String[] g = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] h = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] i = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};
    public final /* synthetic */ int a;

    public static e8c A(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        ts6 ts6VarI = ws6.i();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (xy6.y(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strP = xy6.p(xmlPullParser, strConcat3);
                String strP2 = xy6.p(xmlPullParser, strConcat4);
                String strP3 = xy6.p(xmlPullParser, strConcat5);
                String strP4 = xy6.p(xmlPullParser, strConcat6);
                if (strP == null || strP2 == null) {
                    return e8c.X;
                }
                ts6VarI.a(new m69(strP3 != null ? Long.parseLong(strP3) : 0L, strP, strP4 != null ? Long.parseLong(strP4) : 0L));
            }
        } while (!xy6.v(xmlPullParser, strConcat2));
        return ts6VarI.j();
    }

    public static Object B(uze uzeVar) {
        switch (hr1.t(uzeVar.e())) {
            case 0:
                return null;
            case 1:
                return Boolean.valueOf(((ks6) uzeVar).a);
            case 2:
                return Long.valueOf(uzeVar.f().i());
            case 3:
                return Float.valueOf((float) ((os6) uzeVar).a);
            case 4:
                return ((m1) uzeVar.m()).y();
            case 5:
                return ByteBuffer.wrap(((m1) uzeVar.o()).a).asReadOnlyBuffer();
            case 6:
                es6 es6VarC = uzeVar.c();
                int length = es6VarC.a.length;
                ArrayList arrayList = new ArrayList(length);
                for (int i2 = 0; i2 < length; i2++) {
                    arrayList.add(B(es6VarC.a[i2]));
                }
                return arrayList;
            case 7:
                ct6 ct6VarG = uzeVar.g();
                HashMap map = new HashMap(ct6VarG.a.length / 2);
                Iterator it = new tr(ct6VarG.a).iterator();
                while (true) {
                    ds6 ds6Var = (ds6) it;
                    if (!ds6Var.hasNext()) {
                        return map;
                    }
                    Map.Entry entry = (Map.Entry) ds6Var.next();
                    map.put(B((uze) entry.getKey()), B((uze) entry.getValue()));
                }
            default:
                throw new RuntimeException(wn6.i("Type ", sxe.r(uzeVar.e()), " isn't yet implemented"));
        }
    }

    public static final Activity C(sgc sgcVar) {
        Activity activityD = sgcVar.d();
        if (activityD != null) {
            return activityD;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public static int D(ws8 ws8Var) {
        if (ws8Var.n().a() == 7) {
            return ws8Var.s0();
        }
        ws8Var.z();
        return 0;
    }

    public static boolean E(ws8 ws8Var) {
        Boolean boolValueOf = Boolean.FALSE;
        if (ws8Var.n().a() == 2) {
            boolValueOf = Boolean.valueOf(ws8Var.u0());
        } else {
            ws8Var.z();
        }
        return boolValueOf.booleanValue();
    }

    public static Byte F(ws8 ws8Var) {
        int i2;
        long j;
        if (ws8Var.n().a() != 3) {
            ws8Var.z();
            return (byte) 0;
        }
        byte b2 = ws8Var.readByte();
        if (!ete.M(b2)) {
            switch (b2) {
                case -52:
                    b2 = ws8Var.readByte();
                    if (b2 < 0) {
                        throw new MessageIntegerOverflowException(BigInteger.valueOf(b2 & 255));
                    }
                    break;
                case -51:
                    i2 = ws8Var.readShort();
                    if (i2 < 0 || i2 > 127) {
                        throw new MessageIntegerOverflowException(BigInteger.valueOf(i2 & 65535));
                    }
                    b2 = (byte) i2;
                    break;
                case -50:
                    i2 = ws8Var.readInt();
                    if (i2 < 0 || i2 > 127) {
                        throw ws8.U(i2);
                    }
                    b2 = (byte) i2;
                    break;
                case -49:
                    j = ws8Var.readLong();
                    if (j < 0 || j > 127) {
                        throw ws8.e0(j);
                    }
                    i2 = (int) j;
                    b2 = (byte) i2;
                    break;
                case -48:
                    b2 = ws8Var.readByte();
                    break;
                case -47:
                    i2 = ws8Var.readShort();
                    if (i2 < -128 || i2 > 127) {
                        throw new MessageIntegerOverflowException(BigInteger.valueOf(i2));
                    }
                    b2 = (byte) i2;
                    break;
                case -46:
                    i2 = ws8Var.readInt();
                    if (i2 < -128 || i2 > 127) {
                        throw new MessageIntegerOverflowException(BigInteger.valueOf(i2));
                    }
                    b2 = (byte) i2;
                    break;
                case -45:
                    j = ws8Var.readLong();
                    if (j < -128 || j > 127) {
                        throw new MessageIntegerOverflowException(BigInteger.valueOf(j));
                    }
                    i2 = (int) j;
                    b2 = (byte) i2;
                    break;
                default:
                    throw ws8.r0("Integer", b2);
            }
        }
        return Byte.valueOf(b2);
    }

    public static Double G(ws8 ws8Var, Double d2) {
        double d3;
        if (ws8Var.n().a() != 4) {
            ws8Var.z();
            return d2;
        }
        byte b2 = ws8Var.readByte();
        if (b2 == -54) {
            d3 = ws8Var.m0(4).getFloat(ws8Var.z0);
        } else {
            if (b2 != -53) {
                throw ws8.r0("Float", b2);
            }
            d3 = ws8Var.m0(8).getDouble(ws8Var.z0);
        }
        return Double.valueOf(d3);
    }

    public static Float H(ws8 ws8Var, Float f2) {
        float f3;
        if (ws8Var.n().a() != 4) {
            ws8Var.z();
            return f2;
        }
        byte b2 = ws8Var.readByte();
        if (b2 == -54) {
            f3 = ws8Var.m0(4).getFloat(ws8Var.z0);
        } else {
            if (b2 != -53) {
                throw ws8.r0("Float", b2);
            }
            f3 = (float) ws8Var.m0(8).getDouble(ws8Var.z0);
        }
        return Float.valueOf(f3);
    }

    public static int I(ws8 ws8Var) {
        Integer numValueOf = 0;
        if (ws8Var.n().a() == 3) {
            numValueOf = Integer.valueOf(ws8Var.v0());
        } else {
            ws8Var.z();
        }
        return numValueOf.intValue();
    }

    public static long J(ws8 ws8Var, long j) {
        if (ws8Var.n().a() == 3) {
            return ws8Var.w0();
        }
        ws8Var.z();
        return j;
    }

    public static int K(ws8 ws8Var) {
        if (ws8Var.n().a() == 8) {
            return ws8Var.x0();
        }
        ws8Var.z();
        return 0;
    }

    public static short L(ws8 ws8Var) {
        int i2;
        long j;
        if (ws8Var.n().a() != 3) {
            ws8Var.z();
            return (short) 0;
        }
        byte b2 = ws8Var.readByte();
        if (ete.M(b2)) {
            return b2;
        }
        switch (b2) {
            case -52:
                i2 = ws8Var.readByte() & 255;
                return (short) i2;
            case -51:
                short s = ws8Var.readShort();
                if (s >= 0) {
                    return s;
                }
                throw new MessageIntegerOverflowException(BigInteger.valueOf(s & 65535));
            case -50:
                i2 = ws8Var.readInt();
                if (i2 < 0 || i2 > 32767) {
                    throw ws8.U(i2);
                }
                return (short) i2;
            case -49:
                j = ws8Var.readLong();
                if (j < 0 || j > 32767) {
                    throw ws8.e0(j);
                }
                i2 = (int) j;
                return (short) i2;
            case -48:
                i2 = ws8Var.readByte();
                return (short) i2;
            case -47:
                return ws8Var.readShort();
            case -46:
                i2 = ws8Var.readInt();
                if (i2 < -32768 || i2 > 32767) {
                    throw new MessageIntegerOverflowException(BigInteger.valueOf(i2));
                }
                return (short) i2;
            case -45:
                j = ws8Var.readLong();
                if (j < -32768 || j > 32767) {
                    throw new MessageIntegerOverflowException(BigInteger.valueOf(j));
                }
                i2 = (int) j;
                return (short) i2;
            default:
                throw ws8.r0("Integer", b2);
        }
    }

    public static String M(ws8 ws8Var) {
        if (ws8Var.n().a() == 5) {
            return ws8Var.z0();
        }
        ws8Var.z();
        return null;
    }

    public static String N(ws8 ws8Var, String str) {
        if (ws8Var.n().a() == 5) {
            return ws8Var.z0();
        }
        ws8Var.z();
        return str;
    }

    public static void O(Map map, ByteArrayOutputStream byteArrayOutputStream) {
        jr8 jr8Var = lr8.b;
        mr8 mr8Var = new mr8(new OutputStreamBufferOutput(byteArrayOutputStream, jr8Var.c), jr8Var);
        try {
            mr8Var.o(map.size());
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                mr8Var.U(str);
                y(mr8Var, obj);
            }
        } finally {
            mr8Var.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void P(CharSequence charSequence, Widget widget) {
        k77[] k77VarArr = BottomSheetWidget.B0;
        jc3 jc3VarA = a24.a(new jge(f5a.a, cs.g0(new Object[]{charSequence})), null, 6);
        jc3VarA.f(new hge(f5a.f));
        jc3VarA.b(d5a.c, new hge(f5a.e));
        jc3VarA.d(d5a.b, new hge(f5a.d));
        jc3VarA.a.putBoolean("memorize_keyboard", false);
        ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
        confirmationBottomSheetE.setTargetController(widget);
        rr3 parentController = widget;
        while (parentController.getParentController() != null) {
            parentController = parentController.getParentController();
        }
        ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
        sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
        confirmationBottomSheetE.y0(widget);
        if (sgcVarS != null) {
            vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
            rf0.k(false, vgcVar, true, "BottomSheetWidget");
            sgcVarS.G(vgcVar);
        }
    }

    public static String Q(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    public static String R(int i2) {
        return rf0.f(i2, "ProfileEditItemId(value=", ")");
    }

    public static AbstractList S(e26 e26Var, List list) {
        return list instanceof RandomAccess ? new th7(e26Var, list) : new uh7(e26Var, list);
    }

    public static ArrayList T(ws8 ws8Var, x89 x89Var) {
        if (ws8Var.n().a() != 7) {
            ws8Var.z();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iS0 = ws8Var.s0();
        for (int i2 = 0; i2 < iS0; i2++) {
            arrayList.add(x89Var.f(ws8Var));
        }
        return arrayList;
    }

    public static Set U(ws8 ws8Var, x89 x89Var) {
        if (ws8Var.n().a() != 7) {
            ws8Var.z();
            return Collections.emptySet();
        }
        int iS0 = ws8Var.s0();
        HashSet hashSet = new HashSet(iS0);
        for (int i2 = 0; i2 < iS0; i2++) {
            hashSet.add(x89Var.f(ws8Var));
        }
        return hashSet;
    }

    public static long V(ws8 ws8Var) {
        if (ws8Var.n().a() == 3) {
            return ws8Var.w0();
        }
        ws8Var.z();
        throw new IllegalArgumentException("invalid type " + ws8Var.n());
    }

    public static byte W(Boolean bool) {
        if (bool != null) {
            return !bool.booleanValue() ? (byte) 0 : (byte) 1;
        }
        return (byte) -1;
    }

    public static Boolean X(byte b2) {
        if (b2 == 0) {
            return Boolean.FALSE;
        }
        if (b2 != 1) {
            return null;
        }
        return Boolean.TRUE;
    }

    public static final void c(File file, List list) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), e22.a);
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                outputStreamWriter.write((String) it.next());
                outputStreamWriter.write(10);
            }
            urd.l(outputStreamWriter, null);
        } finally {
        }
    }

    public static void d(Throwable th, Throwable th2) {
        if (th != th2) {
            Integer num = z27.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = oxa.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static final void e(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams) {
        if (view.getParent() == null) {
            viewGroup.addView(view, layoutParams);
        }
    }

    public static final void f(ViewGroup viewGroup, View view, Integer num) {
        if (view.getParent() == null) {
            viewGroup.addView(view, num != null ? num.intValue() : -1);
        }
    }

    public static final yr h(wia... wiaVarArr) {
        yr yrVar = new yr(wiaVarArr.length);
        for (wia wiaVar : wiaVarArr) {
            yrVar.put(wiaVar.a, wiaVar.b);
        }
        return yrVar;
    }

    public static Object i(y0c y0cVar, er3 er3Var) {
        zv1 zv1Var = new zv1(1, urd.y(er3Var));
        zv1Var.n();
        y0cVar.e(new afc(zv1Var, (Object) null));
        zv1Var.d(new ty0(6, y0cVar));
        return zv1Var.m();
    }

    public static final Bundle j(wia... wiaVarArr) {
        Bundle bundle = new Bundle(wiaVarArr.length);
        for (wia wiaVar : wiaVarArr) {
            String str = (String) wiaVar.a;
            Object obj = wiaVar.b;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                ft0.a(bundle, str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
                }
                ft0.b(bundle, str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static nv4 k(g55 g55Var) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = g55Var.length();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (g55Var.q(i3, jElapsedRealtime)) {
                i2++;
            }
        }
        return new nv4(1, 0, length, i2, 2);
    }

    public static synchronized void l() {
        if (!b) {
            kjd.D("native-imagetranscoder");
            b = true;
        }
    }

    public static final boolean m(int i2, int i3) {
        return i2 == i3;
    }

    public static final ViewGroup n(View view) {
        ViewGroup viewGroupN;
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null && (viewGroupN = n(viewGroup)) != null) {
            return viewGroupN;
        }
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    public static final int o(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static void p(File file, File file2) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(new FileOutputStream(file2));
            try {
                oyb.p(fileInputStream, gZIPOutputStream, 8192);
                urd.l(gZIPOutputStream, null);
                urd.l(fileInputStream, null);
            } finally {
            }
        } finally {
        }
    }

    public static final rb9 q(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        rb9 rb9Var = new rb9();
        rb9Var.e(1, i2);
        rb9Var.e(131072, i3);
        rb9Var.e(2, i4);
        rb9Var.e(4, i5);
        rb9Var.e(8, i6);
        rb9Var.e(16, i7);
        rb9Var.e(64, i8);
        rb9Var.e(128, i9);
        rb9Var.e(256, i10);
        rb9Var.e(i11, i12);
        rb9Var.e(i13, i14);
        rb9Var.e(2048, i15);
        rb9Var.e(8192, i16);
        rb9Var.e(65536, i17);
        return rb9Var;
    }

    public static final rb9 r(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        rb9 rb9Var = new rb9();
        rb9Var.e(1, i2);
        rb9Var.e(2, i3);
        rb9Var.e(4, i4);
        rb9Var.e(8, i5);
        rb9Var.e(65536, i6);
        rb9Var.e(16, i7);
        rb9Var.e(32768, i8);
        rb9Var.e(32, i9);
        rb9Var.e(64, i10);
        rb9Var.e(256, i11);
        rb9Var.e(128, i12);
        rb9Var.e(i13, i14);
        rb9Var.e(i15, i16);
        rb9Var.e(i17, i18);
        rb9Var.e(2048, i19);
        return rb9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:464:0x06ce A[Catch: all -> 0x06db, LOOP:28: B:462:0x06c8->B:464:0x06ce, LOOP_END, TryCatch #27 {all -> 0x06db, blocks: (B:461:0x06bd, B:462:0x06c8, B:464:0x06ce, B:467:0x06dd, B:471:0x06e8, B:472:0x06ed, B:473:0x06ee), top: B:544:0x06bd }] */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0709 A[LOOP:29: B:477:0x0703->B:479:0x0709, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:482:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x072c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:490:0x072e A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:530:0x0600 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:573:0x06e5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:575:0x06f1 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v93, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v94, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v95, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.s72 s(defpackage.ws8 r27) {
        /*
            Method dump skipped, instructions count: 1928
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jjd.s(ws8):s72");
    }

    public static final boolean t(int i2) {
        return (i2 & 536870912) != 0;
    }

    public static final boolean u(int i2) {
        return (i2 & Integer.MIN_VALUE) != 0;
    }

    public static final boolean v(int i2) {
        return (i2 & 1073741824) != 0;
    }

    public static ArrayList w(Object... objArr) {
        int length = objArr.length;
        ete.l(length, "arraySize");
        ArrayList arrayList = new ArrayList(xie.F(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static void x(mr8 mr8Var, Map map) throws IOException {
        mr8Var.o(map.size());
        for (Map.Entry entry : map.entrySet()) {
            y(mr8Var, entry.getKey());
            y(mr8Var, entry.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0269  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void y(defpackage.mr8 r17, java.lang.Object r18) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 797
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jjd.y(mr8, java.lang.Object):void");
    }

    public static n69 z(String str) throws XmlPullParserException, IOException, NumberFormatException {
        long j;
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!xy6.y(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.a(null, "Couldn't find xmp metadata");
        }
        po5 po5Var = ws6.b;
        e8c e8cVarA = e8c.X;
        long j2 = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (xy6.y(xmlPullParserNewPullParser, "rdf:Description")) {
                String[] strArr = g;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i3 >= 4) {
                        break loop0;
                    }
                    String strP = xy6.p(xmlPullParserNewPullParser, strArr[i3]);
                    if (strP == null) {
                        i3++;
                    } else if (Integer.parseInt(strP) == 1) {
                        String[] strArr2 = h;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= 4) {
                                break;
                            }
                            String strP2 = xy6.p(xmlPullParserNewPullParser, strArr2[i4]);
                            if (strP2 != null) {
                                j = Long.parseLong(strP2);
                                if (j == -1) {
                                    break;
                                }
                            } else {
                                i4++;
                            }
                        }
                        j = -9223372036854775807L;
                        String[] strArr3 = i;
                        while (true) {
                            if (i2 >= 2) {
                                po5 po5Var2 = ws6.b;
                                e8cVarA = e8c.X;
                                break;
                            }
                            String strP3 = xy6.p(xmlPullParserNewPullParser, strArr3[i2]);
                            if (strP3 != null) {
                                e8cVarA = ws6.o(new m69(0L, "image/jpeg", 0L), new m69(Long.parseLong(strP3), "video/mp4", 0L));
                                break;
                            }
                            i2++;
                        }
                        j2 = j;
                    }
                }
                return null;
            }
            if (xy6.y(xmlPullParserNewPullParser, "Container:Directory")) {
                e8cVarA = A(xmlPullParserNewPullParser, "Container", "Item");
            } else if (xy6.y(xmlPullParserNewPullParser, "GContainer:Directory")) {
                e8cVarA = A(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!xy6.v(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (e8cVarA.isEmpty()) {
            return null;
        }
        return new n69(j2, e8cVarA);
    }

    @Override // defpackage.ljd
    public final float a(View view, ViewGroup viewGroup) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                if (viewGroup.getLayoutDirection() != 1) {
                    break;
                } else {
                    break;
                }
            case 2:
                break;
            default:
                if (viewGroup.getLayoutDirection() != 1) {
                    break;
                } else {
                    break;
                }
        }
        return view.getTranslationX() + viewGroup.getWidth();
    }

    @Override // defpackage.ljd
    public float b(View view, ViewGroup viewGroup) {
        return view.getTranslationY();
    }
}
