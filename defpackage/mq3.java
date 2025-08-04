package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import java.util.Collection;

/* loaded from: classes2.dex */
public interface mq3 {
    mq3 a();

    mq3 b();

    nq3 build();

    mq3 c(Rect rect, float f);

    default mq3 d() {
        return this;
    }

    mq3 e(Collection collection);

    default mq3 f(float f, float f2) {
        return this;
    }

    mq3 g(float f);

    mq3 h(Bundle bundle);

    default mq3 i(lge lgeVar) {
        return this;
    }

    mq3 j(View view);

    default mq3 k() {
        return this;
    }
}
