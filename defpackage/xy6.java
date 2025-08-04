package defpackage;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.work.WorkRequest;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.richvector.EnhancedVectorDrawable;
import one.me.sdk.uikit.common.button.OneMeButton;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import org.xmlpull.v1.XmlPullParser;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndReason;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public abstract class xy6 {
    public static Context a;
    public static Boolean b;
    public static final long[] c = {WorkRequest.MIN_BACKOFF_MILLIS, 15000};
    public static volatile mt7 d = new oa2();
    public static final gu6 e = new gu6(15);
    public static final /* synthetic */ int f = 0;

    public static Bitmap A(Context context, int i) {
        int i2;
        switch (i) {
            case 0:
                i2 = o9a.a;
                break;
            case 1:
                i2 = o9a.b;
                break;
            case 2:
                i2 = o9a.m;
                break;
            case 3:
                i2 = o9a.s;
                break;
            case 4:
                i2 = o9a.t;
                break;
            case 5:
                i2 = o9a.u;
                break;
            case 6:
                i2 = o9a.v;
                break;
            case 7:
                i2 = o9a.w;
                break;
            case 8:
                i2 = o9a.x;
                break;
            case 9:
                i2 = o9a.y;
                break;
            case 10:
                i2 = o9a.c;
                break;
            case 11:
                i2 = o9a.d;
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                i2 = o9a.e;
                break;
            case 13:
                i2 = o9a.f;
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                i2 = o9a.g;
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                i2 = o9a.h;
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                i2 = o9a.i;
                break;
            case LangUtils.HASH_SEED /* 17 */:
                i2 = o9a.j;
                break;
            case 18:
                i2 = o9a.k;
                break;
            case 19:
                i2 = o9a.l;
                break;
            case 20:
                i2 = o9a.n;
                break;
            case 21:
                i2 = o9a.o;
                break;
            case 22:
                i2 = o9a.p;
                break;
            case 23:
                i2 = o9a.q;
                break;
            default:
                i2 = o9a.r;
                break;
        }
        Drawable drawableN = am7.n(context, i2);
        if (drawableN instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawableN).getBitmap();
        }
        return null;
    }

    public static View B(Context context, jea jeaVar, lea leaVar) {
        if (jeaVar instanceof gea) {
            OneMeButton oneMeButton = new OneMeButton(context, null);
            oneMeButton.d(Integer.valueOf(((gea) jeaVar).a), true);
            a24.Z(oneMeButton, 300L, new wfc(9, jeaVar));
            return oneMeButton;
        }
        if (!(jeaVar instanceof hea)) {
            if (!(jeaVar instanceof iea)) {
                if (jeaVar == null) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            raa raaVar = new raa(context);
            raaVar.setPadding(0, 0, 0, 0);
            raaVar.setListener(new duf(raaVar, leaVar, jeaVar));
            return raaVar;
        }
        hea heaVar = (hea) jeaVar;
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(gq3.b(context, heaVar.a));
        int iX = a24.X(heaVar.b * dh4.c().getDisplayMetrics().density);
        imageView.setPadding(iX, iX, iX, iX);
        float f2 = 32;
        imageView.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
        imageView.setOutlineProvider(new eu3(heaVar.c * dh4.c().getDisplayMetrics().density));
        a24.Z(imageView, 300L, new wfc(10, heaVar));
        return imageView;
    }

    public static final int C(float f2) {
        return f2 >= ((float) 16) ? 2 : 1;
    }

    public static void a(Appendable appendable, Object obj, u16 u16Var) {
        if (u16Var != null) {
            appendable.append((CharSequence) u16Var.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            appendable.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            appendable.append(((Character) obj).charValue());
        } else {
            appendable.append(String.valueOf(obj));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x069f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:408:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x06ec A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0707 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(defpackage.gf3 r36, defpackage.id7 r37, java.util.ArrayList r38, int r39) {
        /*
            Method dump skipped, instructions count: 1813
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy6.b(gf3, id7, java.util.ArrayList, int):void");
    }

    public static final void c(View view) {
        char c2 = view.getContext().getResources().getConfiguration().getLayoutDirection() != 1 ? (char) 2 : (char) 1;
        int i = 1;
        if (c2 != 1) {
            if (c2 != 2) {
                throw null;
            }
            i = 0;
        }
        view.setLayoutDirection(i);
    }

    public static final Layout d(Context context, p97 p97Var, CharSequence charSequence, int i, TextPaint textPaint, u16 u16Var) {
        int iC = C(textPaint.getTextSize() / context.getResources().getDisplayMetrics().density);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.append((char) 8288);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.setSpan(new c1f(context, iC, false, u16Var), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        int iC2 = p97Var.a(spannableStringBuilder, textPaint, i, Integer.MAX_VALUE, false, TextUtils.TruncateAt.END).getLineCount() > 1 ? i - me4.c(sxe.f(iC), dh4.c().getDisplayMetrics().density, a24.X(sxe.i(iC) * dh4.c().getDisplayMetrics().density)) : i;
        int i2 = iC2;
        Layout layoutA = p97Var.a(spannableStringBuilder, textPaint, iC2, 1, false, TextUtils.TruncateAt.END);
        if (i2 == i) {
            return layoutA;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(layoutA.getText().subSequence(0, layoutA.getEllipsisStart(0) + 1));
        spannableStringBuilder2.append((char) 8288);
        spannableStringBuilder2.append((CharSequence) " ");
        spannableStringBuilder2.setSpan(new c1f(context, iC, false, u16Var), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
        return p97Var.a(spannableStringBuilder2, textPaint, i, 1, false, TextUtils.TruncateAt.END);
    }

    public static void e(StringBuilder sb, Object obj) {
        int iLastIndexOf;
        if (obj == null) {
            sb.append("null");
            return;
        }
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
            simpleName = simpleName.substring(iLastIndexOf + 1);
        }
        sb.append(simpleName);
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
    }

    public static int f(Context context) {
        int iL;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Point point = new Point();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getSize(point);
        }
        int iSqrt = (int) Math.sqrt(Math.pow(point.y, 2.0d) + Math.pow(point.x, 2.0d));
        Canvas canvas = new Canvas();
        int iMin = Math.min(canvas.getMaximumBitmapWidth(), canvas.getMaximumBitmapHeight());
        if (iMin > 0) {
            iSqrt = Math.min(iSqrt, iMin);
        }
        try {
            iL = wx3.l();
        } catch (Exception unused) {
            iL = 0;
        }
        return iL > 0 ? Math.min(iSqrt, iL) : iSqrt;
    }

    public static void g(StateListDrawable stateListDrawable, pda pdaVar) {
        Drawable stateDrawable = stateListDrawable.getStateDrawable(stateListDrawable.findStateDrawableIndex(new int[]{R.attr.state_checked}));
        EnhancedVectorDrawable enhancedVectorDrawable = stateDrawable instanceof EnhancedVectorDrawable ? (EnhancedVectorDrawable) stateDrawable : null;
        if (enhancedVectorDrawable == null) {
            return;
        }
        Drawable stateDrawable2 = stateListDrawable.getStateDrawable(stateListDrawable.findStateDrawableIndex(new int[]{-16842912}));
        GradientDrawable gradientDrawable = stateDrawable2 instanceof GradientDrawable ? (GradientDrawable) stateDrawable2 : null;
        if (gradientDrawable == null) {
            return;
        }
        pdaVar.getIcon();
        xs7.P(enhancedVectorDrawable, "circle_background", -16745729);
        gradientDrawable.setStroke(a24.X(2 * dh4.c().getDisplayMetrics().density), pdaVar.h().j);
    }

    public static void h(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static float i(float f2, float f3, float f4) {
        return f2 < f3 ? f3 : f2 > f4 ? f4 : f2;
    }

    public static int j(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    public static void k(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final v2b l(pj5 pj5Var) {
        p02 p02Var;
        pj5 pj5VarK;
        boolean z = false;
        int i = 5;
        i02.l.getClass();
        h02 h02Var = h02.a;
        if (!(pj5Var instanceof p02) || (pj5VarK = (p02Var = (p02) pj5Var).k()) == null) {
            return new v2b(pj5Var, bw4.a, z, i);
        }
        if (p02Var.b != -3) {
        }
        return new v2b(pj5VarK, p02Var.a, z, i);
    }

    public static t73 m(String str, String str2) {
        u90 u90Var = new u90(str, str2);
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(pjb.a(u90.class));
        return new t73(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 1, new zx1(15, u90Var), hashSet3);
    }

    public static StateListDrawable n(Context context) {
        EnhancedVectorDrawable enhancedVectorDrawable = new EnhancedVectorDrawable(context, mnb.ic_check_filled_24);
        s59 s59Var = km4.y0;
        s59Var.n(context).g();
        xs7.P(enhancedVectorDrawable, "circle_background", -16745729);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        float f2 = 24;
        gradientDrawable.setSize(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        gradientDrawable.setColor(0);
        gradientDrawable.setStroke(a24.X(2 * dh4.c().getDisplayMetrics().density), s59Var.n(context).g().h().j);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, enhancedVectorDrawable);
        stateListDrawable.addState(new int[]{-16842912}, gradientDrawable);
        return stateListDrawable;
    }

    public static t73 o(String str, yc5 yc5Var) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(pjb.a(u90.class));
        for (Class cls : new Class[0]) {
            n06.j(cls, "Null interface");
            hashSet.add(pjb.a(cls));
        }
        oe4 oe4VarA = oe4.a(Context.class);
        if (!(!hashSet.contains(oe4VarA.a))) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        hashSet2.add(oe4VarA);
        return new t73(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 1, new e44(str, 18, yc5Var), hashSet3);
    }

    public static String p(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    public static final ConversationEndReason q(wfd wfdVar) {
        switch (wfdVar == null ? -1 : nfd.$EnumSwitchMapping$0[wfdVar.ordinal()]) {
            case -1:
                return null;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return ConversationEndReason.Canceled.INSTANCE;
            case 2:
                return ConversationEndReason.Rejected.INSTANCE;
            case 3:
                return ConversationEndReason.Hangup.INSTANCE;
            case 4:
                return ConversationEndReason.Missed.INSTANCE;
            case 5:
                return ConversationEndReason.SignalingTimeout.INSTANCE;
            case 6:
                return ConversationEndReason.Busy.INSTANCE;
            case 7:
                return new ConversationEndReason.Error(new RuntimeException("Closed by the server error"));
            case 8:
                return ConversationEndReason.RemovedFromCall.INSTANCE;
            case 9:
                return ConversationEndReason.AcceptedOnAnotherDevice.INSTANCE;
            case 10:
                return ConversationEndReason.EndedForAll.INSTANCE;
            case 11:
                return ConversationEndReason.CallTimeout.INSTANCE;
        }
    }

    public static lq6 r(InputStream inputStream) throws IOException {
        int iJ;
        mq6 mq6Var = (mq6) mq6.d.getValue();
        int i = mq6Var.a;
        byte[] bArr = new byte[i];
        if (inputStream.markSupported()) {
            try {
                inputStream.mark(i);
                iJ = swb.J(inputStream, bArr, i);
            } finally {
                inputStream.reset();
            }
        } else {
            iJ = swb.J(inputStream, bArr, i);
        }
        lq6 lq6VarA = mq6Var.c.a(iJ, bArr);
        boolean zEquals = lq6VarA.equals(o84.m);
        lq6 lq6Var = lq6.c;
        if (zEquals) {
            lq6VarA = lq6Var;
        }
        if (lq6VarA != lq6Var) {
            return lq6VarA;
        }
        List list = mq6Var.b;
        if (list == null) {
            return lq6Var;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            lq6 lq6VarA2 = ((kq6) it.next()).a(iJ, bArr);
            if (lq6VarA2 != lq6Var) {
                return lq6VarA2;
            }
        }
        return lq6Var;
    }

    public static final int s(View view) {
        return w(view) ? view.getRight() : view.getLeft();
    }

    public static ArrayList t(Toolbar toolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < toolbar.getChildCount(); i++) {
            View childAt = toolbar.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    public static final boolean u(ApiInvocationException apiInvocationException) {
        String str;
        int i = apiInvocationException.a;
        if (i == 102 || i == 103) {
            return true;
        }
        return i == 100 && (((str = apiInvocationException.b) != null && h0e.R(str, "session_key", false)) || hhd.f(apiInvocationException.c, "session_key"));
    }

    public static boolean v(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static final boolean w(View view) {
        return view.getContext().getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public static boolean x(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 2;
    }

    public static boolean y(XmlPullParser xmlPullParser, String str) {
        return x(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    public static final void z(int i, int i2, int i3, int i4, View view, View view2) {
        if (w(view)) {
            view.layout(view2.getMeasuredWidth() - i3, i2, view2.getMeasuredWidth() - i, i4);
        } else {
            view.layout(i, i2, i3, i4);
        }
    }
}
