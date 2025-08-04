package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class j8 extends r1g {
    public final /* synthetic */ int k;

    public /* synthetic */ j8(int i) {
        this.k = i;
    }

    @Override // defpackage.r1g
    public final Intent f(Object obj) {
        Bundle bundleExtra;
        switch (this.k) {
            case 0:
                return new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", (String[]) obj);
            case 1:
                return (Intent) obj;
            default:
                jz6 jz6Var = (jz6) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = jz6Var.b;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        jz6Var = new jz6(jz6Var.a, null, jz6Var.c, jz6Var.o);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", jz6Var);
                if (Log.isLoggable("FragmentManager", 2)) {
                    intent.toString();
                }
                return intent;
        }
    }

    @Override // defpackage.r1g
    public gvf m(Context context, Object obj) {
        switch (this.k) {
            case 0:
                String[] strArr = (String[]) obj;
                if (strArr.length == 0) {
                    return new gvf(1, iw4.a);
                }
                for (String str : strArr) {
                    if (d8.d(context, str) != 0) {
                        return null;
                    }
                }
                int iS = ju7.S(strArr.length);
                if (iS < 16) {
                    iS = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iS);
                for (String str2 : strArr) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new gvf(1, linkedHashMap);
            default:
                return super.m(context, obj);
        }
    }

    @Override // defpackage.r1g
    public final Object y(Intent intent, int i) {
        switch (this.k) {
            case 0:
                iw4 iw4Var = iw4.a;
                if (i == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList = new ArrayList(intArrayExtra.length);
                        for (int i2 : intArrayExtra) {
                            arrayList.add(Boolean.valueOf(i2 == 0));
                        }
                        break;
                    }
                }
                break;
        }
        return new h8(intent, i);
    }
}
