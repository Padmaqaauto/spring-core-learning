package se.lexicon.wallet.dao;

import org.springframework.stereotype.Repository;
import se.lexicon.wallet.model.Wallet;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class WalletDaoImpl implements WalletDao {

    private final Map<Long, Wallet> wallets = new HashMap<>();

    @Override
    public void save(Wallet wallet) {
        wallets.put(wallet.getId(), wallet);
    }

    @Override
    public Optional<Wallet> findById(Long id) {
        return Optional.ofNullable(wallets.get(id));
    }
}