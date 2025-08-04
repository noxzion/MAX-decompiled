package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.view.ViewGroup;
import java.util.List;

/* loaded from: classes.dex */
public interface fc7 {
    void A(String str, Intent intent, int i, Bundle bundle);

    void B(int i, String str);

    void F(String str, String[] strArr, int i);

    void I(Activity activity);

    List V();

    Activity a();

    void f(String str);

    void k(String str, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle);

    void startActivity(Intent intent);

    f8 w(ViewGroup viewGroup, Bundle bundle);
}
