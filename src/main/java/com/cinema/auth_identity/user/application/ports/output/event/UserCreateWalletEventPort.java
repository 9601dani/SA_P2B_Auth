package com.cinema.auth_identity.user.application.ports.output.event;

import java.util.UUID;

public interface UserCreateWalletEventPort {
    void publishUserCreateWallet(UUID userId);
}
