package defpackage;

import java.io.IOException;
import ru.ok.android.api.core.ApiException;

/* loaded from: classes.dex */
public final class ez0 implements hl {
    @Override // defpackage.hl
    public final void debugApiException(vk vkVar, fl flVar, ApiException apiException) {
        udd.S("ApiProviderTag", "debugApiException: " + flVar.getUri() + " " + apiException.getMessage(), apiException);
    }

    @Override // defpackage.hl
    public final void debugApiRequest(vk vkVar, fl flVar, wk wkVar) {
        udd.q("ApiProviderTag", "debugApiRequest: " + flVar.getUri());
    }

    @Override // defpackage.hl
    public final m67 debugApiResponseFail(vk vkVar, fl flVar, m67 m67Var) {
        udd.T("ApiProviderTag", "debugApiResponseFail: " + flVar.getUri(), new Object[0]);
        return m67Var;
    }

    @Override // defpackage.hl
    public final m67 debugApiResponseOk(vk vkVar, fl flVar, m67 m67Var) {
        udd.q("ApiProviderTag", "debugApiResponseOk: " + flVar.getUri());
        return m67Var;
    }

    @Override // defpackage.hl
    public final void debugIoException(vk vkVar, fl flVar, IOException iOException) {
        udd.S("ApiProviderTag", "debugIoException: " + flVar.getUri() + " " + iOException.getMessage(), iOException);
    }
}
