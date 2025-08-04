package defpackage;

import java.io.IOException;
import ru.ok.android.api.core.ApiException;

/* loaded from: classes2.dex */
public interface hl {
    public static final gl a = new gl();

    default void debugApiException(vk vkVar, fl flVar, ApiException apiException) {
    }

    default void debugApiRequest(vk vkVar, fl flVar, wk wkVar) {
    }

    default m67 debugApiResponseFail(vk vkVar, fl flVar, m67 m67Var) {
        return m67Var;
    }

    default m67 debugApiResponseOk(vk vkVar, fl flVar, m67 m67Var) {
        return m67Var;
    }

    default void debugIoException(vk vkVar, fl flVar, IOException iOException) {
    }
}
