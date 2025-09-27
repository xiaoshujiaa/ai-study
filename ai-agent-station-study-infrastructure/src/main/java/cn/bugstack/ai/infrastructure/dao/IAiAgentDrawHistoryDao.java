package cn.bugstack.ai.infrastructure.dao;

import cn.bugstack.ai.infrastructure.dao.po.AiAgentDrawHistory;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * AI智能体拖拉拽配置历史表 DAO
 * @author bugstack虫洞栈
 * @description AI智能体拖拉拽配置历史表数据访问对象
 */
@Mapper
public interface IAiAgentDrawHistoryDao {

    /**
     * 插入历史记录
     * @param aiAgentDrawHistory 历史记录对象
     * @return 影响行数
     */
    int insert(AiAgentDrawHistory aiAgentDrawHistory);

    /**
     * 根据ID删除历史记录
     * @param id 主键ID
     * @return 影响行数
     */
    int deleteById(Long id);

    /**
     * 根据配置ID删除所有历史记录
     * @param configId 配置ID
     * @return 影响行数
     */
    int deleteByConfigId(String configId);

    /**
     * 根据配置ID删除指定版本之前的历史记录
     * @param configId 配置ID
     * @param version 版本号
     * @return 影响行数
     */
    int deleteByConfigIdAndVersionBefore(String configId, Integer version);

    /**
     * 根据ID查询历史记录
     * @param id 主键ID
     * @return 历史记录对象
     */
    AiAgentDrawHistory queryById(Long id);

    /**
     * 根据配置ID和版本号查询历史记录
     * @param configId 配置ID
     * @param version 版本号
     * @return 历史记录对象
     */
    AiAgentDrawHistory queryByConfigIdAndVersion(String configId, Integer version);

    /**
     * 根据配置ID查询所有历史记录
     * @param configId 配置ID
     * @return 历史记录列表
     */
    List<AiAgentDrawHistory> queryByConfigId(String configId);

    /**
     * 根据配置ID查询最新版本的历史记录
     * @param configId 配置ID
     * @return 历史记录对象
     */
    AiAgentDrawHistory queryLatestByConfigId(String configId);

    /**
     * 根据变更类型查询历史记录
     * @param changeType 变更类型
     * @return 历史记录列表
     */
    List<AiAgentDrawHistory> queryByChangeType(String changeType);

    /**
     * 根据变更人查询历史记录
     * @param changeBy 变更人
     * @return 历史记录列表
     */
    List<AiAgentDrawHistory> queryByChangeBy(String changeBy);

    /**
     * 查询指定配置ID的版本数量
     * @param configId 配置ID
     * @return 版本数量
     */
    int countVersionsByConfigId(String configId);

}