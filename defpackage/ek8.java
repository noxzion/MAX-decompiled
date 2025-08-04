package defpackage;

import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Insets;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import ru.ok.android.commons.app.ApplicationProvider;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public abstract class ek8 {
    public static final sj0 a = new sj0(0);
    public static final String[] b = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
    public static final int[] c = {44100, 48000, 32000};
    public static final int[] o = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] X = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    public static final int[] Y = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] Z = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    public static final int[] w0 = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};
    public static final String[] x0 = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] y0 = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] z0 = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static int A(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (!((i & (-2097152)) == -2097152) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return -1;
        }
        int i6 = c[i5];
        if (i2 == 2) {
            i6 /= 2;
        } else if (i2 == 0) {
            i6 /= 4;
        }
        int i7 = (i >>> 9) & 1;
        if (i3 == 3) {
            return ((((i2 == 3 ? o[i4 - 1] : X[i4 - 1]) * 12) / i6) + i7) * 4;
        }
        int i8 = i2 == 3 ? i3 == 2 ? Y[i4 - 1] : Z[i4 - 1] : w0[i4 - 1];
        if (i2 == 3) {
            return ((i8 * 144) / i6) + i7;
        }
        return (((i3 == 1 ? 72 : 144) * i8) / i6) + i7;
    }

    public static final View B(t97 t97Var) {
        if (L(t97Var)) {
            return (View) t97Var.getValue();
        }
        return null;
    }

    public static final int C(t97 t97Var) {
        if (t97Var.a()) {
            return ((View) t97Var.getValue()).getMeasuredHeight();
        }
        return 0;
    }

    public static final int D(t97 t97Var) {
        if (t97Var.a()) {
            return ((View) t97Var.getValue()).getMeasuredWidth();
        }
        return 0;
    }

    public static Object E(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return ht0.a(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static final WindowManager F(Context context) {
        return (WindowManager) context.getSystemService("window");
    }

    public static final void G(Context context, String str) {
        if (str.length() == 0) {
            return;
        }
        try {
            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(str);
            Linkify.addLinks(spannableNewSpannable, 1);
            URLSpan[] uRLSpanArr = (URLSpan[]) spannableNewSpannable.getSpans(0, spannableNewSpannable.length(), URLSpan.class);
            if (true ^ (uRLSpanArr.length == 0)) {
                if (uRLSpanArr.length == 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                str = uRLSpanArr[0].getURL();
            }
        } catch (Throwable unused) {
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            e.getMessage();
        }
    }

    public static void H(int i, ff3 ff3Var, ghb ghbVar, boolean z) {
        me3 me3Var;
        me3 me3Var2;
        me3 me3Var3;
        me3 me3Var4;
        if (ff3Var.m) {
            return;
        }
        if (!(ff3Var instanceof gf3) && ff3Var.z() && k(ff3Var)) {
            gf3.V(ff3Var, ghbVar, new sj0(0));
        }
        me3 me3VarI = ff3Var.i(2);
        me3 me3VarI2 = ff3Var.i(4);
        int iD = me3VarI.d();
        int iD2 = me3VarI2.d();
        HashSet hashSet = me3VarI.a;
        char c2 = 0;
        if (hashSet != null && me3VarI.c) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                me3 me3Var5 = (me3) it.next();
                ff3 ff3Var2 = me3Var5.d;
                int i2 = i + 1;
                boolean zK = k(ff3Var2);
                if (ff3Var2.z() && zK) {
                    gf3.V(ff3Var2, ghbVar, new sj0(0));
                }
                me3 me3Var6 = ff3Var2.I;
                me3 me3Var7 = ff3Var2.K;
                char c3 = ((me3Var5 == me3Var6 && (me3Var4 = me3Var7.f) != null && me3Var4.c) || (me3Var5 == me3Var7 && (me3Var3 = me3Var6.f) != null && me3Var3.c)) ? (char) 1 : c2;
                int i3 = ff3Var2.p0[c2];
                if (i3 != 3 || zK) {
                    if (!ff3Var2.z()) {
                        if (me3Var5 == me3Var6 && me3Var7.f == null) {
                            int iE = me3Var6.e() + iD;
                            ff3Var2.J(iE, ff3Var2.q() + iE);
                            H(i2, ff3Var2, ghbVar, z);
                        } else if (me3Var5 == me3Var7 && me3Var6.f == null) {
                            int iE2 = iD - me3Var7.e();
                            ff3Var2.J(iE2 - ff3Var2.q(), iE2);
                            H(i2, ff3Var2, ghbVar, z);
                        } else if (c3 != 0 && !ff3Var2.x()) {
                            V(i2, ff3Var2, ghbVar, z);
                        }
                    }
                } else if (i3 == 3 && ff3Var2.v >= 0 && ff3Var2.u >= 0 && ((ff3Var2.g0 == 8 || (ff3Var2.r == 0 && ff3Var2.W == 0.0f)) && !ff3Var2.x() && !ff3Var2.F && c3 != 0 && !ff3Var2.x())) {
                    W(i2, ff3Var, ghbVar, ff3Var2, z);
                }
                c2 = 0;
            }
        }
        if (ff3Var instanceof bd6) {
            return;
        }
        HashSet hashSet2 = me3VarI2.a;
        if (hashSet2 != null && me3VarI2.c) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                me3 me3Var8 = (me3) it2.next();
                ff3 ff3Var3 = me3Var8.d;
                int i4 = i + 1;
                boolean zK2 = k(ff3Var3);
                if (ff3Var3.z() && zK2) {
                    gf3.V(ff3Var3, ghbVar, new sj0(0));
                }
                me3 me3Var9 = ff3Var3.I;
                me3 me3Var10 = ff3Var3.K;
                boolean z2 = (me3Var8 == me3Var9 && (me3Var2 = me3Var10.f) != null && me3Var2.c) || (me3Var8 == me3Var10 && (me3Var = me3Var9.f) != null && me3Var.c);
                int i5 = ff3Var3.p0[0];
                if (i5 != 3 || zK2) {
                    if (!ff3Var3.z()) {
                        if (me3Var8 == me3Var9 && me3Var10.f == null) {
                            int iE3 = me3Var9.e() + iD2;
                            ff3Var3.J(iE3, ff3Var3.q() + iE3);
                            H(i4, ff3Var3, ghbVar, z);
                        } else if (me3Var8 == me3Var10 && me3Var9.f == null) {
                            int iE4 = iD2 - me3Var10.e();
                            ff3Var3.J(iE4 - ff3Var3.q(), iE4);
                            H(i4, ff3Var3, ghbVar, z);
                        } else if (z2 && !ff3Var3.x()) {
                            V(i4, ff3Var3, ghbVar, z);
                        }
                    }
                } else if (i5 == 3 && ff3Var3.v >= 0 && ff3Var3.u >= 0) {
                    if (ff3Var3.g0 != 8) {
                        if (ff3Var3.r == 0) {
                            if (ff3Var3.W == 0.0f) {
                            }
                        }
                    }
                    if (!ff3Var3.x() && !ff3Var3.F && z2 && !ff3Var3.x()) {
                        W(i4, ff3Var, ghbVar, ff3Var3, z);
                    }
                }
            }
        }
        ff3Var.m = true;
    }

    public static final void I(ViewStub viewStub, View view, s16 s16Var) {
        if (K(viewStub)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) viewStub.getParent();
        int iIndexOfChild = viewGroup.indexOfChild(viewStub);
        viewGroup.removeViewInLayout(viewStub);
        ViewGroup.LayoutParams layoutParams = viewStub.getLayoutParams();
        layoutParams.height = view.getLayoutParams().height;
        layoutParams.width = view.getLayoutParams().width;
        view.setId(viewStub.getId());
        viewGroup.addView(view, iIndexOfChild, layoutParams);
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    public static boolean J(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    public static final boolean K(ViewStub viewStub) {
        return viewStub.getParent() == null;
    }

    public static final boolean L(t97 t97Var) {
        return t97Var.a() && ((View) t97Var.getValue()).getVisibility() == 0;
    }

    public static ArrayList M(Collection collection, j26 j26Var) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(j26Var.mo45apply(it.next()));
            } catch (Throwable th) {
                throw new RuntimeException(th);
            }
        }
        return arrayList;
    }

    public static xu5[] N(ArrayList arrayList) {
        int size = arrayList.size();
        xu5[] xu5VarArr = new xu5[size];
        for (int i = 0; i < size; i++) {
            xu5 xu5Var = ((n58) arrayList.get(i)).a;
            if (xu5Var == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            xu5VarArr[i] = xu5Var;
        }
        return xu5VarArr;
    }

    public static n69 Q(String str) throws XmlPullParserException, IOException, NumberFormatException {
        long j;
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!n06.v(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.a(null, "Couldn't find xmp metadata");
        }
        po5 po5Var = ws6.b;
        e8c e8cVarS = e8c.X;
        long j2 = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (n06.v(xmlPullParserNewPullParser, "rdf:Description")) {
                String[] strArr = x0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String strN = n06.n(xmlPullParserNewPullParser, strArr[i2]);
                    if (strN == null) {
                        i2++;
                    } else if (Integer.parseInt(strN) == 1) {
                        String[] strArr2 = y0;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= 4) {
                                break;
                            }
                            String strN2 = n06.n(xmlPullParserNewPullParser, strArr2[i3]);
                            if (strN2 != null) {
                                j = Long.parseLong(strN2);
                                if (j == -1) {
                                    break;
                                }
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        String[] strArr3 = z0;
                        while (true) {
                            if (i >= 2) {
                                po5 po5Var2 = ws6.b;
                                e8cVarS = e8c.X;
                                break;
                            }
                            String strN3 = n06.n(xmlPullParserNewPullParser, strArr3[i]);
                            if (strN3 != null) {
                                e8cVarS = ws6.o(new l69(0L, "image/jpeg", 0L), new l69(Long.parseLong(strN3), "video/mp4", 0L));
                                break;
                            }
                            i++;
                        }
                        j2 = j;
                    }
                }
                return null;
            }
            if (n06.v(xmlPullParserNewPullParser, "Container:Directory")) {
                e8cVarS = S(xmlPullParserNewPullParser, "Container", "Item");
            } else if (n06.v(xmlPullParserNewPullParser, "GContainer:Directory")) {
                e8cVarS = S(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!n06.t(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (e8cVarS.isEmpty()) {
            return null;
        }
        return new n69(j2, e8cVarS);
    }

    public static e8c S(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        ts6 ts6VarI = ws6.i();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (n06.v(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strN = n06.n(xmlPullParser, strConcat3);
                String strN2 = n06.n(xmlPullParser, strConcat4);
                String strN3 = n06.n(xmlPullParser, strConcat5);
                String strN4 = n06.n(xmlPullParser, strConcat6);
                if (strN == null || strN2 == null) {
                    return e8c.X;
                }
                ts6VarI.a(new l69(strN3 != null ? Long.parseLong(strN3) : 0L, strN, strN4 != null ? Long.parseLong(strN4) : 0L));
            }
        } while (!n06.t(xmlPullParser, strConcat2));
        return ts6VarI.j();
    }

    public static final void T(View view, Runnable runnable) {
        if (Looper.getMainLooper().isCurrentThread()) {
            runnable.run();
            return;
        }
        Handler handler = view.getHandler();
        if (handler != null) {
            handler.postAtFrontOfQueue(runnable);
        } else {
            view.post(runnable);
        }
    }

    public static void U(List list) {
        if (list.isEmpty()) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(list);
        list.clear();
        list.addAll(linkedHashSet);
    }

    public static void V(int i, ff3 ff3Var, ghb ghbVar, boolean z) {
        float f = ff3Var.d0;
        me3 me3Var = ff3Var.I;
        int iD = me3Var.f.d();
        me3 me3Var2 = ff3Var.K;
        int iD2 = me3Var2.f.d();
        int iE = me3Var.e() + iD;
        int iE2 = iD2 - me3Var2.e();
        if (iD == iD2) {
            f = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iQ = ff3Var.q();
        int i2 = (iD2 - iD) - iQ;
        if (iD > iD2) {
            i2 = (iD - iD2) - iQ;
        }
        int i3 = ((int) (i2 > 0 ? (f * i2) + 0.5f : f * i2)) + iD;
        int i4 = i3 + iQ;
        if (iD > iD2) {
            i4 = i3 - iQ;
        }
        ff3Var.J(i3, i4);
        H(i + 1, ff3Var, ghbVar, z);
    }

    public static void W(int i, ff3 ff3Var, ghb ghbVar, ff3 ff3Var2, boolean z) {
        float f = ff3Var2.d0;
        me3 me3Var = ff3Var2.I;
        int iE = me3Var.e() + me3Var.f.d();
        me3 me3Var2 = ff3Var2.K;
        int iD = me3Var2.f.d() - me3Var2.e();
        if (iD >= iE) {
            int iQ = ff3Var2.q();
            if (ff3Var2.g0 != 8) {
                int i2 = ff3Var2.r;
                if (i2 == 2) {
                    iQ = (int) (ff3Var2.d0 * 0.5f * (ff3Var instanceof gf3 ? ff3Var.q() : ff3Var.T.q()));
                } else if (i2 == 0) {
                    iQ = iD - iE;
                }
                iQ = Math.max(ff3Var2.u, iQ);
                int i3 = ff3Var2.v;
                if (i3 > 0) {
                    iQ = Math.min(i3, iQ);
                }
            }
            int i4 = iE + ((int) ((f * ((iD - iE) - iQ)) + 0.5f));
            ff3Var2.J(i4, iQ + i4);
            H(i + 1, ff3Var2, ghbVar, z);
        }
    }

    public static void X(int i, ff3 ff3Var, ghb ghbVar) {
        float f = ff3Var.e0;
        me3 me3Var = ff3Var.J;
        int iD = me3Var.f.d();
        me3 me3Var2 = ff3Var.L;
        int iD2 = me3Var2.f.d();
        int iE = me3Var.e() + iD;
        int iE2 = iD2 - me3Var2.e();
        if (iD == iD2) {
            f = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iK = ff3Var.k();
        int i2 = (iD2 - iD) - iK;
        if (iD > iD2) {
            i2 = (iD - iD2) - iK;
        }
        int i3 = (int) (i2 > 0 ? (f * i2) + 0.5f : f * i2);
        int i4 = iD + i3;
        int i5 = i4 + iK;
        if (iD > iD2) {
            i4 = iD - i3;
            i5 = i4 - iK;
        }
        ff3Var.K(i4, i5);
        f0(i + 1, ff3Var, ghbVar);
    }

    public static void Y(int i, ff3 ff3Var, ghb ghbVar, ff3 ff3Var2) {
        float f = ff3Var2.e0;
        me3 me3Var = ff3Var2.J;
        int iE = me3Var.e() + me3Var.f.d();
        me3 me3Var2 = ff3Var2.L;
        int iD = me3Var2.f.d() - me3Var2.e();
        if (iD >= iE) {
            int iK = ff3Var2.k();
            if (ff3Var2.g0 != 8) {
                int i2 = ff3Var2.s;
                if (i2 == 2) {
                    iK = (int) (f * 0.5f * (ff3Var instanceof gf3 ? ff3Var.k() : ff3Var.T.k()));
                } else if (i2 == 0) {
                    iK = iD - iE;
                }
                iK = Math.max(ff3Var2.x, iK);
                int i3 = ff3Var2.y;
                if (i3 > 0) {
                    iK = Math.min(i3, iK);
                }
            }
            int i4 = iE + ((int) ((f * ((iD - iE) - iK)) + 0.5f));
            ff3Var2.K(i4, iK + i4);
            f0(i + 1, ff3Var2, ghbVar);
        }
    }

    public static ArrayList Z(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        arrayList.addAll(collection);
        ArrayList arrayList2 = new ArrayList();
        if (arrayList.size() <= 0 || arrayList.size() > 1000) {
            while (arrayList.size() != 0) {
                List listSubList = arrayList.subList(0, arrayList.size() <= 1000 ? arrayList.size() : 1000);
                ArrayList arrayList3 = new ArrayList(listSubList.size());
                arrayList3.addAll(listSubList);
                listSubList.clear();
                arrayList2.add(arrayList3);
            }
        } else {
            arrayList2.add(arrayList);
        }
        return arrayList2;
    }

    public static void a0(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public static final void b(int i, String str) {
        if (i < 0) {
            throw new RuntimeException(wn6.i("Unable to locate '", str, "' in program"));
        }
    }

    public static final long b0(long j) {
        int i = zp4.o;
        boolean z = j > 0;
        if (z) {
            return zp4.e(zp4.h(j, mt0.Q(999999L, eq4.NANOSECONDS)));
        }
        if (z) {
            throw new NoWhenBranchMatchedException();
        }
        return 0L;
    }

    public static final void c(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        iu7.f(16);
        throw new RuntimeException(me4.i(str, ": glError 0x", d8.F(16, iGlGetError & 4294967295L)));
    }

    public static boolean c0(nv9 nv9Var, bw9 bw9Var, j26 j26Var) {
        if (!(nv9Var instanceof q3e)) {
            return false;
        }
        try {
            Object obj = ((q3e) nv9Var).get();
            if (obj == null) {
                cw4.a(bw9Var);
                return true;
            }
            try {
                Object objMo45apply = j26Var.mo45apply(obj);
                Objects.requireNonNull(objMo45apply, "The mapper returned a null ObservableSource");
                nv9 nv9Var2 = (nv9) objMo45apply;
                if (nv9Var2 instanceof q3e) {
                    try {
                        Object obj2 = ((q3e) nv9Var2).get();
                        if (obj2 == null) {
                            cw4.a(bw9Var);
                            return true;
                        }
                        lv9 lv9Var = new lv9(bw9Var, obj2);
                        bw9Var.d(lv9Var);
                        lv9Var.run();
                    } catch (Throwable th) {
                        a0(th);
                        cw4.b(th, bw9Var);
                        return true;
                    }
                } else {
                    nv9Var2.a(bw9Var);
                }
                return true;
            } catch (Throwable th2) {
                a0(th2);
                cw4.b(th2, bw9Var);
                return true;
            }
        } catch (Throwable th3) {
            a0(th3);
            cw4.b(th3, bw9Var);
            return true;
        }
    }

    public static final void d(ViewGroup viewGroup, View view, Integer num) {
        if (view.getParent() == null) {
            viewGroup.addView(view, num != null ? num.intValue() : -1);
        }
    }

    public static final void d0(bve bveVar) {
        bveVar.c(z24.class, new lq9(25));
        bveVar.e(p8b.class, new n5b(3));
        bveVar.e(i5b.class, new y7b(0));
        bveVar.c(pf4.class, new lq9(26));
        bveVar.c(pf4.class, new lq9(27));
        bveVar.c(pf4.class, new lq9(28));
        bveVar.c(pf4.class, new lq9(29));
        bveVar.e(ia.class, new n5b(4));
    }

    public static final void e0(bve bveVar) {
        bveVar.c(pf4.class, new w8d(4));
    }

    public static boolean f(Iterable iterable, v1b v1bVar) {
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            try {
                if (v1bVar.test(it.next())) {
                    return true;
                }
            } catch (Throwable th) {
                throw new RuntimeException(th);
            }
        }
        return false;
    }

    public static void f0(int i, ff3 ff3Var, ghb ghbVar) {
        me3 me3Var;
        me3 me3Var2;
        me3 me3Var3;
        me3 me3Var4;
        me3 me3Var5;
        if (ff3Var.n) {
            return;
        }
        if (!(ff3Var instanceof gf3) && ff3Var.z() && k(ff3Var)) {
            gf3.V(ff3Var, ghbVar, new sj0(0));
        }
        me3 me3VarI = ff3Var.i(3);
        me3 me3VarI2 = ff3Var.i(5);
        int iD = me3VarI.d();
        int iD2 = me3VarI2.d();
        HashSet hashSet = me3VarI.a;
        if (hashSet != null && me3VarI.c) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                me3 me3Var6 = (me3) it.next();
                ff3 ff3Var2 = me3Var6.d;
                int i2 = i + 1;
                boolean zK = k(ff3Var2);
                if (ff3Var2.z() && zK) {
                    gf3.V(ff3Var2, ghbVar, new sj0(0));
                }
                me3 me3Var7 = ff3Var2.J;
                me3 me3Var8 = ff3Var2.L;
                boolean z = (me3Var6 == me3Var7 && (me3Var5 = me3Var8.f) != null && me3Var5.c) || (me3Var6 == me3Var8 && (me3Var4 = me3Var7.f) != null && me3Var4.c);
                int i3 = ff3Var2.p0[1];
                if (i3 != 3 || zK) {
                    if (!ff3Var2.z()) {
                        if (me3Var6 == me3Var7 && me3Var8.f == null) {
                            int iE = me3Var7.e() + iD;
                            ff3Var2.K(iE, ff3Var2.k() + iE);
                            f0(i2, ff3Var2, ghbVar);
                        } else if (me3Var6 == me3Var8 && me3Var7.f == null) {
                            int iE2 = iD - me3Var8.e();
                            ff3Var2.K(iE2 - ff3Var2.k(), iE2);
                            f0(i2, ff3Var2, ghbVar);
                        } else if (z && !ff3Var2.y()) {
                            X(i2, ff3Var2, ghbVar);
                        }
                    }
                } else if (i3 == 3 && ff3Var2.y >= 0 && ff3Var2.x >= 0 && (ff3Var2.g0 == 8 || (ff3Var2.s == 0 && ff3Var2.W == 0.0f))) {
                    if (!ff3Var2.y() && !ff3Var2.F && z && !ff3Var2.y()) {
                        Y(i2, ff3Var, ghbVar, ff3Var2);
                    }
                }
            }
        }
        if (ff3Var instanceof bd6) {
            return;
        }
        HashSet hashSet2 = me3VarI2.a;
        if (hashSet2 != null && me3VarI2.c) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                me3 me3Var9 = (me3) it2.next();
                ff3 ff3Var3 = me3Var9.d;
                int i4 = i + 1;
                boolean zK2 = k(ff3Var3);
                if (ff3Var3.z() && zK2) {
                    gf3.V(ff3Var3, ghbVar, new sj0(0));
                }
                me3 me3Var10 = ff3Var3.J;
                me3 me3Var11 = ff3Var3.L;
                boolean z2 = (me3Var9 == me3Var10 && (me3Var3 = me3Var11.f) != null && me3Var3.c) || (me3Var9 == me3Var11 && (me3Var2 = me3Var10.f) != null && me3Var2.c);
                int i5 = ff3Var3.p0[1];
                if (i5 != 3 || zK2) {
                    if (!ff3Var3.z()) {
                        if (me3Var9 == me3Var10 && me3Var11.f == null) {
                            int iE3 = me3Var10.e() + iD2;
                            ff3Var3.K(iE3, ff3Var3.k() + iE3);
                            f0(i4, ff3Var3, ghbVar);
                        } else if (me3Var9 == me3Var11 && me3Var10.f == null) {
                            int iE4 = iD2 - me3Var11.e();
                            ff3Var3.K(iE4 - ff3Var3.k(), iE4);
                            f0(i4, ff3Var3, ghbVar);
                        } else if (z2 && !ff3Var3.y()) {
                            X(i4, ff3Var3, ghbVar);
                        }
                    }
                } else if (i5 == 3 && ff3Var3.y >= 0 && ff3Var3.x >= 0) {
                    if (ff3Var3.g0 != 8) {
                        if (ff3Var3.s == 0) {
                            if (ff3Var3.W == 0.0f) {
                            }
                        }
                    }
                    if (!ff3Var3.y() && !ff3Var3.F && z2 && !ff3Var3.y()) {
                        Y(i4, ff3Var, ghbVar, ff3Var3);
                    }
                }
            }
        }
        me3 me3VarI3 = ff3Var.i(6);
        if (me3VarI3.a != null && me3VarI3.c) {
            int iD3 = me3VarI3.d();
            Iterator it3 = me3VarI3.a.iterator();
            while (it3.hasNext()) {
                me3 me3Var12 = (me3) it3.next();
                ff3 ff3Var4 = me3Var12.d;
                int i6 = i + 1;
                boolean zK3 = k(ff3Var4);
                if (ff3Var4.z() && zK3) {
                    gf3.V(ff3Var4, ghbVar, new sj0(0));
                }
                if (ff3Var4.p0[1] != 3 || zK3) {
                    if (!ff3Var4.z() && me3Var12 == (me3Var = ff3Var4.M)) {
                        int iE5 = me3Var12.e() + iD3;
                        if (ff3Var4.E) {
                            int i7 = iE5 - ff3Var4.a0;
                            int i8 = ff3Var4.V + i7;
                            ff3Var4.Z = i7;
                            ff3Var4.J.l(i7);
                            ff3Var4.L.l(i8);
                            me3Var.l(iE5);
                            ff3Var4.l = true;
                        }
                        f0(i6, ff3Var4, ghbVar);
                    }
                }
            }
        }
        ff3Var.n = true;
    }

    public static final void g(View view, sy6 sy6Var, u16 u16Var) {
        up0 up0Var = sy6Var.b;
        int i = up0Var != null ? up0Var.b : 0;
        int i2 = i == 0 ? -1 : uy6.$EnumSwitchMapping$0[hr1.t(i)];
        if (i2 == -1 || i2 == 1) {
            new rrd(view, sy6Var, u16Var);
        } else if (i2 == 2) {
            new hf(view, sy6Var, u16Var);
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            new C0005if(view, sy6Var, 1, u16Var, 40);
        }
    }

    public static void g0(Parcel parcel, int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iN0 = n0(parcel, i);
        parcel.writeBundle(bundle);
        o0(parcel, iN0);
    }

    public static void h(View view) {
        g(view, new sy6(3, null, 2), null);
    }

    public static void h0(Parcel parcel, int i, Float f) {
        if (f == null) {
            return;
        }
        p0(parcel, i, 4);
        parcel.writeFloat(f.floatValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void i(kotlin.coroutines.Continuation r4) {
        /*
            boolean r0 = r4 instanceof defpackage.id4
            if (r0 == 0) goto L13
            r0 = r4
            id4 r0 = (defpackage.id4) r0
            int r1 = r0.X
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.X = r1
            goto L18
        L13:
            id4 r0 = new id4
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.X
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L2b:
            defpackage.wx3.H(r4)
            goto L47
        L2f:
            defpackage.wx3.H(r4)
            r0.X = r3
            zv1 r4 = new zv1
            kotlin.coroutines.Continuation r0 = defpackage.urd.y(r0)
            r4.<init>(r3, r0)
            r4.n()
            java.lang.Object r4 = r4.m()
            if (r4 != r1) goto L47
            return
        L47:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek8.i(kotlin.coroutines.Continuation):void");
    }

    public static void i0(Parcel parcel, int i, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iN0 = n0(parcel, i);
        parcel.writeStrongBinder(iBinder);
        o0(parcel, iN0);
    }

    public static final int j(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        c("glCreateShader type=" + i);
        GLES20.glShaderSource(iGlCreateShader, str);
        c("glShaderSource");
        GLES20.glCompileShader(iGlCreateShader);
        c("glCompileShader");
        int[] iArr = {1};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        udd.s("j", "Could not compile shader " + i + ": " + GLES20.glGetShaderInfoLog(iGlCreateShader), null);
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }

    public static void j0(Parcel parcel, int i, Parcelable parcelable, int i2) {
        if (parcelable == null) {
            return;
        }
        int iN0 = n0(parcel, i);
        parcelable.writeToParcel(parcel, i2);
        o0(parcel, iN0);
    }

    public static boolean k(ff3 ff3Var) {
        int[] iArr = ff3Var.p0;
        int i = iArr[0];
        int i2 = iArr[1];
        ff3 ff3Var2 = ff3Var.T;
        gf3 gf3Var = ff3Var2 != null ? (gf3) ff3Var2 : null;
        if (gf3Var != null) {
            int i3 = gf3Var.p0[0];
        }
        if (gf3Var != null) {
            int i4 = gf3Var.p0[1];
        }
        boolean z = i == 1 || ff3Var.A() || i == 2 || (i == 3 && ff3Var.r == 0 && ff3Var.W == 0.0f && ff3Var.t(0)) || (i == 3 && ff3Var.r == 1 && ff3Var.u(0, ff3Var.q()));
        boolean z2 = i2 == 1 || ff3Var.B() || i2 == 2 || (i2 == 3 && ff3Var.s == 0 && ff3Var.W == 0.0f && ff3Var.t(1)) || (i2 == 3 && ff3Var.s == 1 && ff3Var.u(1, ff3Var.k()));
        if (ff3Var.W <= 0.0f || !(z || z2)) {
            return z && z2;
        }
        return true;
    }

    public static void k0(Parcel parcel, int i, String str) {
        if (str == null) {
            return;
        }
        int iN0 = n0(parcel, i);
        parcel.writeString(str);
        o0(parcel, iN0);
    }

    public static pq3 l(k22 k22Var) {
        switch (k22Var.ordinal()) {
            case 0:
                return new pq3(f2a.x, new hge(rhc.j), Integer.valueOf(phc.c), Integer.valueOf(j9a.G), 4);
            case 1:
                return new pq3(f2a.L, new hge(rhc.w), Integer.valueOf(phc.c), Integer.valueOf(j9a.G), 4);
            case 2:
                return new pq3(f2a.w, new hge(rhc.t), Integer.valueOf(phc.D1), Integer.valueOf(j9a.G), 4);
            case 3:
                return new pq3(f2a.K, new hge(rhc.u), Integer.valueOf(phc.B1), Integer.valueOf(j9a.G), 4);
            case 4:
                return new pq3(f2a.H, new hge(rhc.s), Integer.valueOf(phc.l1), Integer.valueOf(j9a.G), 4);
            case 5:
                return new pq3(f2a.G, new hge(rhc.r), Integer.valueOf(phc.l1), Integer.valueOf(j9a.G), 4);
            case 6:
                return new pq3(f2a.J, new hge(rhc.v), Integer.valueOf(phc.u1), Integer.valueOf(j9a.G), 4);
            case 7:
                return new pq3(f2a.P, new hge(rhc.B), Integer.valueOf(phc.v1), Integer.valueOf(j9a.G), 4);
            case 8:
                return new pq3(f2a.F, new hge(rhc.q), Integer.valueOf(j9a.J), Integer.valueOf(phc.C), Integer.valueOf(j9a.F));
            case 9:
                return new pq3(f2a.F, new hge(rhc.p), Integer.valueOf(j9a.J), Integer.valueOf(phc.C), Integer.valueOf(j9a.F));
            case 10:
                return new pq3(f2a.F, new hge(rhc.C), Integer.valueOf(j9a.J), Integer.valueOf(phc.C), Integer.valueOf(j9a.F));
            case 11:
                return new pq3(f2a.D, new hge(rhc.n), Integer.valueOf(j9a.J), Integer.valueOf(phc.x), Integer.valueOf(j9a.F));
            case Protos.Attaches.Attach.PRESENT /* 12 */:
            case 13:
                return new pq3(f2a.E, new hge(rhc.o), Integer.valueOf(j9a.J), Integer.valueOf(phc.x), Integer.valueOf(j9a.F));
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new pq3(f2a.y, new hge(rhc.k), Integer.valueOf(j9a.J), Integer.valueOf(phc.T), Integer.valueOf(j9a.F));
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new pq3(f2a.M, new hge(rhc.y), Integer.valueOf(phc.l), Integer.valueOf(j9a.G), 4);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new pq3(qhc.a, new hge(rhc.x), Integer.valueOf(phc.N0), Integer.valueOf(j9a.G), 4);
            case LangUtils.HASH_SEED /* 17 */:
                return new pq3(f2a.z, new hge(rhc.l), Integer.valueOf(phc.C0), Integer.valueOf(j9a.G), 4);
            case 18:
                return new pq3(f2a.O, new hge(rhc.A), Integer.valueOf(j9a.J), Integer.valueOf(phc.o1), Integer.valueOf(j9a.F));
            case 19:
                return new pq3(f2a.N, new hge(rhc.z), Integer.valueOf(j9a.J), Integer.valueOf(phc.x), Integer.valueOf(j9a.F));
            case 20:
                return new pq3(f2a.A, new hge(rhc.m), Integer.valueOf(j9a.J), Integer.valueOf(phc.x), Integer.valueOf(j9a.F));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static void l0(Parcel parcel, int i, Parcelable[] parcelableArr, int i2) {
        if (parcelableArr == null) {
            return;
        }
        int iN0 = n0(parcel, i);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i2);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        o0(parcel, iN0);
    }

    public static ArrayList m(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (long j : jArr) {
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static void m0(Parcel parcel, List list, int i) {
        if (list == null) {
            return;
        }
        int iN0 = n0(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcelable parcelable = (Parcelable) list.get(i2);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        o0(parcel, iN0);
    }

    public static long[] n(List list) {
        if (list == null) {
            return null;
        }
        int size = list.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            jArr[i] = ((Long) list.get(i)).longValue();
        }
        return jArr;
    }

    public static int n0(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static nv4 o(f55 f55Var) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = f55Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (f55Var.s(i2, jElapsedRealtime)) {
                i++;
            }
        }
        return new nv4(1, 0, length, i, 1);
    }

    public static void o0(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    public static boolean p(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    int i4 = i3 + 1;
                    if (i3 == 0 && cCharAt != '(') {
                        break;
                    }
                    if (cCharAt != '(') {
                        if (cCharAt == ')' && i2 - 1 == 0 && i3 != str.length() - 1) {
                            break;
                        }
                    } else {
                        i2++;
                    }
                    i++;
                    i3 = i4;
                } else if (i2 == 0) {
                    return hhd.f(h0e.B0(str.substring(1, str.length() - 1)).toString(), str2);
                }
            }
        }
        return false;
    }

    public static void p0(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    public static final Object q(long j, Continuation continuation) {
        jue jueVar = jue.a;
        if (j <= 0) {
            return jueVar;
        }
        zv1 zv1Var = new zv1(1, urd.y(continuation));
        zv1Var.n();
        if (j < Long.MAX_VALUE) {
            z(zv1Var.getContext()).mo17scheduleResumeAfterDelay(j, zv1Var);
        }
        Object objM = zv1Var.m();
        return objM == pu3.a ? objM : jueVar;
    }

    public static final Object r(long j, Continuation continuation) {
        Object objQ = q(b0(j), continuation);
        return objQ == pu3.a ? objQ : jue.a;
    }

    public static List s(Iterable iterable, v1b v1bVar) {
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            try {
                if (v1bVar.test(obj)) {
                    arrayList.add(obj);
                }
            } catch (Throwable th) {
                throw new RuntimeException(th);
            }
        }
        return arrayList;
    }

    public static final View t(View view, int i) {
        if (view.getId() == i) {
            return view;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                View view2 = (View) parent;
                if (view2.getId() == i) {
                    return view2;
                }
            }
        }
        return null;
    }

    public static Object u(Iterable iterable) {
        if (iterable == null) {
            return null;
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Application w() {
        Application application = ApplicationProvider.a;
        if (application != null) {
            return application;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static final Integer x(View view) {
        Insets insets;
        if (Build.VERSION.SDK_INT < 30) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets != null) {
                return Integer.valueOf(rootWindowInsets.getSystemWindowInsetBottom());
            }
            return null;
        }
        WindowInsets rootWindowInsets2 = view.getRootWindowInsets();
        if (rootWindowInsets2 == null || (insets = rootWindowInsets2.getInsets(8)) == null) {
            return null;
        }
        return Integer.valueOf(insets.bottom);
    }

    public static final hd4 z(hu3 hu3Var) {
        fu3 fu3Var = hu3Var.get(cqc.c);
        hd4 hd4Var = fu3Var instanceof hd4 ? (hd4) fu3Var : null;
        return hd4Var == null ? p74.a : hd4Var;
    }

    public abstract View O(int i);

    public abstract boolean P();
}
