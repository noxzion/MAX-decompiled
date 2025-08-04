package defpackage;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.fragment.app.b;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public abstract class ic7 {
    public static final LinkedHashMap a = new LinkedHashMap();

    public static final fc7 a(Activity activity, boolean z) {
        fc7 fc7Var;
        fc7 fc7Var2 = (fc7) a.get(activity);
        if (fc7Var2 == null) {
            fc7Var2 = null;
            if (z && (activity instanceof b)) {
                zkc zkcVarE = ((b) activity).P().E("LifecycleHandler");
                if (zkcVarE instanceof fc7) {
                    fc7Var = (fc7) zkcVarE;
                    fc7Var2 = fc7Var;
                }
            } else {
                ComponentCallbacks2 componentCallbacks2FindFragmentByTag = activity.getFragmentManager().findFragmentByTag("LifecycleHandler");
                if (componentCallbacks2FindFragmentByTag instanceof fc7) {
                    fc7Var = (fc7) componentCallbacks2FindFragmentByTag;
                    fc7Var2 = fc7Var;
                }
            }
        }
        if (fc7Var2 != null) {
            fc7Var2.I(activity);
        }
        return fc7Var2;
    }
}
