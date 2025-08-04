package defpackage;

import android.media.MediaDrmException;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.recyclerview.widget.b;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import one.me.chats.list.ChatsListWidget;
import one.me.sdk.arch.Widget;
import org.apache.http.HttpStatus;
import ru.ok.android.api.core.ApiCaptchaException;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.api.core.ApiInvocationParamException;
import ru.ok.android.api.core.ApiLoginException;
import ru.ok.android.api.json.JsonParseException;
import ru.ok.android.api.session.ApiRecreateSessionException;
import ru.ok.android.api.session.ApiSessionChangedException;

/* loaded from: classes2.dex */
public final class oa2 implements h67, v1b, gm8, m35, ps5, mt7, rm0, jbe {
    public static final oa2 a = new oa2();
    public static final oa2 b = new oa2();
    public static final /* synthetic */ oa2 c = new oa2();
    public static final lb5 o = new lb5();
    public static final oa2 X = new oa2();
    public static final oa2 Y = new oa2();

    public static nac A(byte[] bArr, lg8 lg8Var, int i) {
        if ((i & 1) != 0) {
            lg8Var = null;
        }
        int length = bArr.length;
        long length2 = bArr.length;
        long j = 0;
        long j2 = length;
        byte[] bArr2 = nze.a;
        if ((j | j2) < 0 || j > length2 || length2 - j < j2) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return new nac(bArr, lg8Var, length, 0);
    }

    public static qqe C(List list) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f31 f31Var = (f31) it.next();
            int i = lwf.a[f31Var.a.a.ordinal()];
            xm1 xm1Var = f31Var.a;
            if (i == 1) {
                hashSet.add(xm1Var.b);
            } else if (i == 2) {
                hashSet2.add(xm1Var.b);
            } else if (i == 3) {
                hashSet3.add(xm1Var.b);
            }
        }
        return new qqe(hashSet2);
    }

    public static oa2 D(b37[] b37VarArr) {
        if (b37VarArr.length > 31) {
            throw new IllegalArgumentException(String.format("Can not use type `%s` with JacksonFeatureSet: too many entries (%d > 31)", b37VarArr[0].getClass().getName(), Integer.valueOf(b37VarArr.length)));
        }
        for (b37 b37Var : b37VarArr) {
            if (b37Var.a()) {
                b37Var.b();
            }
        }
        return new oa2();
    }

    public static boolean E() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static bmd F(CharSequence charSequence, boolean z) {
        SpannableString spannableString;
        try {
            spannableString = new SpannableString(charSequence);
            mt0.f(spannableString, z);
        } catch (IndexOutOfBoundsException unused) {
            if (charSequence instanceof Spannable) {
                mt0.f((Spannable) charSequence, z);
            }
            spannableString = new SpannableString(charSequence);
        }
        return new bmd(spannableString);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void H(defpackage.mv3 r16, java.util.List r17) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa2.H(mv3, java.util.List):void");
    }

    public static void I(List list) {
        List listD;
        list.size();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            mv3 mv3Var = (mv3) list.get(i);
            if (i == 0) {
                nne nneVar = nne.a;
                listD = nne.b().d();
            } else {
                listD = null;
            }
            try {
                H(mv3Var, listD);
                mv3Var.getClass();
                ng5.J(new File(mv3Var.c));
            } catch (Throwable unused) {
                if (listD != null) {
                    nne nneVar2 = nne.a;
                    nne.b().a(listD);
                }
            }
        }
    }

    public static ArrayList y(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((vhb) obj) != vhb.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((vhb) it.next()).a);
        }
        return arrayList2;
    }

    public static byte[] z(List list) {
        wr0 wr0Var = new wr0();
        Iterator it = y(list).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            wr0Var.u0(str.length());
            wr0Var.z0(0, str.length(), str);
        }
        return wr0Var.n0(wr0Var.b);
    }

    public xs7 B(vu5 vu5Var) {
        int i = 1;
        int i2 = 0;
        String str = vu5Var.A0;
        if (str != null) {
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new xo(i2);
                case "application/x-icy":
                    return new mo6();
                case "application/id3":
                    return new vo6(null);
                case "application/x-emsg":
                    return new xo(i);
                case "application/x-scte35":
                    return new qmd();
            }
        }
        String strValueOf = String.valueOf(str);
        throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
    }

    public boolean G(vu5 vu5Var) {
        String str = vu5Var.A0;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // defpackage.m35
    public Map a(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.m35
    /* renamed from: b */
    public k35 mo28b() {
        throw new IllegalStateException();
    }

    @Override // defpackage.m35
    /* renamed from: c */
    public mw3 mo29c(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.rm0
    public void clear() {
    }

    @Override // defpackage.m35
    public byte[] d() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // defpackage.m35
    public boolean e(byte[] bArr, String str) {
        throw new IllegalStateException();
    }

    @Override // defpackage.gm8
    public void f(pl8 pl8Var, boolean z) {
    }

    @Override // defpackage.m35
    public void g(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // defpackage.m35
    public void h(byte[] bArr) {
    }

    @Override // defpackage.m35
    public byte[] i(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // defpackage.m35
    public void j(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.m35
    /* renamed from: k */
    public i35 mo30k(byte[] bArr, List list, int i, HashMap map) {
        throw new IllegalStateException();
    }

    @Override // defpackage.m35
    public int l() {
        return 1;
    }

    @Override // defpackage.mt7
    public Map m(Map map) {
        return map == null ? new HashMap() : map;
    }

    @Override // defpackage.jbe
    public long n(int i, long j, float f) {
        if (i > 6) {
            i = 6;
        }
        long jPow = ((long) Math.pow(2.0d, i)) * 1000;
        return jPow + ((long) (jPow * f)) + j;
    }

    @Override // defpackage.m35
    public void o(mv4 mv4Var) {
    }

    @Override // defpackage.rm0
    public boolean p(int i) {
        return false;
    }

    @Override // defpackage.h67
    public Object parse(m67 m67Var) throws JsonParseException {
        Object apiInvocationParamException;
        m67Var.s();
        String strH = null;
        int iD = 0;
        String strH2 = null;
        String strH3 = null;
        String strF0 = null;
        String strF02 = null;
        String strT = null;
        String strV = null;
        while (m67Var.hasNext()) {
            String strT2 = m67Var.T();
            switch (strT2.hashCode()) {
                case -1125973592:
                    if (!strT2.equals("ver_redirect_url")) {
                        m67Var.z();
                        break;
                    } else {
                        m67Var.H();
                        break;
                    }
                case -830722045:
                    if (!strT2.equals("error_field")) {
                        m67Var.z();
                        break;
                    } else {
                        strF0 = m67Var.f0();
                        break;
                    }
                case -22145738:
                    if (!strT2.equals("session_key")) {
                        m67Var.z();
                        break;
                    } else {
                        strH = m67Var.H();
                        break;
                    }
                case 96784904:
                    if (!strT2.equals("error")) {
                        m67Var.z();
                        break;
                    } else {
                        strH3 = m67Var.H();
                        break;
                    }
                case 329868490:
                    if (!strT2.equals("error_msg")) {
                        m67Var.z();
                        break;
                    } else {
                        strH3 = m67Var.H();
                        break;
                    }
                case 438353305:
                    if (!strT2.equals("session_secret_key")) {
                        m67Var.z();
                        break;
                    } else {
                        strH2 = m67Var.H();
                        break;
                    }
                case 717465530:
                    if (!strT2.equals("custom_error")) {
                        m67Var.z();
                        break;
                    } else if (m67Var.peek() == 110) {
                        m67Var.z();
                        break;
                    } else {
                        m67Var.s();
                        while (m67Var.hasNext()) {
                            strT = m67Var.T();
                            strV = m67Var.V();
                        }
                        m67Var.q();
                        break;
                    }
                case 1635686852:
                    if (!strT2.equals("error_code")) {
                        m67Var.z();
                        break;
                    } else {
                        iD = m67Var.D();
                        break;
                    }
                case 1635703681:
                    if (!strT2.equals("error_data")) {
                        m67Var.z();
                        break;
                    } else {
                        strF02 = m67Var.f0();
                        break;
                    }
                case 1636060774:
                    if (!strT2.equals("error_page")) {
                        m67Var.z();
                        break;
                    } else {
                        int iPeek = m67Var.peek();
                        if (iPeek == 110) {
                            m67Var.z();
                            break;
                        } else if (iPeek == 123) {
                            m67Var.s();
                            while (m67Var.hasNext()) {
                                String strT3 = m67Var.T();
                                if (strT3.hashCode() == 954925063 && strT3.equals("message")) {
                                    int iPeek2 = m67Var.peek();
                                    if (iPeek2 == 110) {
                                        m67Var.z();
                                    } else if (iPeek2 != 123) {
                                        m67Var.H();
                                    } else {
                                        m67Var.s();
                                        while (m67Var.hasNext()) {
                                            String strT4 = m67Var.T();
                                            if (strT4.hashCode() == 106748362 && strT4.equals("plain")) {
                                                m67Var.H();
                                            } else {
                                                m67Var.z();
                                            }
                                        }
                                        m67Var.q();
                                    }
                                } else {
                                    m67Var.z();
                                }
                            }
                            m67Var.q();
                            break;
                        } else {
                            m67Var.H();
                            break;
                        }
                    }
                    break;
                default:
                    m67Var.z();
                    break;
            }
        }
        m67Var.q();
        if (iD == 100) {
            apiInvocationParamException = new ApiInvocationParamException(strH3, strF0, 100, strF02, strT, strV);
        } else {
            if (iD == 107) {
                if (strH == null) {
                    throw new JsonParseException("No sessionKey");
                }
                if (strH2 != null) {
                    return new ApiSessionChangedException(strH3, strH, strH2);
                }
                throw new JsonParseException("No sessionSecretKey");
            }
            apiInvocationParamException = iD != 401 ? iD != 403 ? (iD == 102 || iD == 103) ? new ApiRecreateSessionException(iD, strH3) : new ApiInvocationException(strH3, strF0, iD, strF02, strT, strV) : new ApiCaptchaException(strH3, strF0, HttpStatus.SC_FORBIDDEN, strF02, strT, strV) : new ApiLoginException(strH3, strF0, HttpStatus.SC_UNAUTHORIZED, strF02, strT, strV);
        }
        return apiInvocationParamException;
    }

    @Override // defpackage.rm0
    public e13 q() {
        return null;
    }

    @Override // defpackage.rm0
    public void r(int i, e13 e13Var) {
    }

    @Override // defpackage.m35
    public void release() {
    }

    @Override // defpackage.rm0
    public void s(int i, e13 e13Var) {
    }

    @Override // defpackage.ps5
    public Widget t(String str, b bVar) {
        ChatsListWidget chatsListWidget = new ChatsListWidget(str);
        chatsListWidget.C0 = bVar;
        if (chatsListWidget.isAttached()) {
            chatsListWidget.n0().setRecycledViewPool(bVar);
        }
        return chatsListWidget;
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        return lce.a(((Number) obj).intValue());
    }

    @Override // defpackage.rm0
    public e13 u() {
        return null;
    }

    @Override // defpackage.rm0
    public e13 v(int i) {
        return null;
    }

    @Override // defpackage.gm8
    public boolean x(pl8 pl8Var) {
        return false;
    }
}
