package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import androidx.core.net.ParseException;
import java.util.HashMap;
import java.util.Locale;
import kotlin.coroutines.Continuation;
import one.me.webview.FaqWebViewWidget;

/* loaded from: classes2.dex */
public final class m85 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ FaqWebViewWidget Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m85(FaqWebViewWidget faqWebViewWidget, Continuation continuation) {
        super(2, continuation);
        this.Z = faqWebViewWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((m85) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        m85 m85Var = new m85(this.Z, continuation);
        m85Var.Y = obj;
        return m85Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ou3 ou3Var;
        String strDecode;
        String strSubstring;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        FaqWebViewWidget faqWebViewWidget = this.Z;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var2 = (ou3) this.Y;
            pb5 pb5Var = faqWebViewWidget.X;
            this.Y = ou3Var2;
            this.X = 1;
            Object objB = pb5Var.b(this);
            if (objB == pu3Var) {
                return pu3Var;
            }
            obj = objB;
            ou3Var = ou3Var2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ou3Var = (ou3) this.Y;
            wx3.H(obj);
        }
        String str = (String) obj;
        str.getClass();
        if (!str.startsWith("mailto:")) {
            throw new ParseException("Not a mailto scheme");
        }
        int iIndexOf = str.indexOf(35);
        String strSubstring2 = iIndexOf != -1 ? str.substring(0, iIndexOf) : str;
        int iIndexOf2 = strSubstring2.indexOf(63);
        if (iIndexOf2 == -1) {
            strDecode = Uri.decode(strSubstring2.substring(7));
            strSubstring = null;
        } else {
            strDecode = Uri.decode(strSubstring2.substring(7, iIndexOf2));
            strSubstring = strSubstring2.substring(iIndexOf2 + 1);
        }
        HashMap map = new HashMap();
        if (strSubstring != null) {
            for (String str2 : strSubstring.split("&")) {
                String[] strArrSplit = str2.split("=", 2);
                if (strArrSplit.length != 0) {
                    map.put(Uri.decode(strArrSplit[0]).toLowerCase(Locale.ROOT), strArrSplit.length > 1 ? Uri.decode(strArrSplit[1]) : null);
                }
            }
        }
        String str3 = (String) map.get("to");
        if (str3 != null) {
            strDecode = me4.i(strDecode, ", ", str3);
        }
        map.put("to", strDecode);
        String strU = d8.u(faqWebViewWidget.getContext(), zea.a);
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse(str));
        intent.putExtra("android.intent.extra.SUBJECT", (String) map.get("subject"));
        intent.putExtra("android.intent.extra.CC", (String) map.get("cc"));
        intent.putExtra("android.intent.extra.TEXT", (String) map.get("body"));
        try {
            faqWebViewWidget.startActivity(Intent.createChooser(intent, strU));
        } catch (ActivityNotFoundException e) {
            udd.s(ou3Var.getClass().getName(), "error no email app found", e);
        }
        return jue.a;
    }
}
