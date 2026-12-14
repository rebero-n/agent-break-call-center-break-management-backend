package auca.example.agentbreak.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;
import auca.example.agentbreak.model.Team;
import auca.example.agentbreak.repository.TeamRepository;

@Service 
public class TeamService{
    private final TeamRepository teamRepository;
    public TeamService (TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }
    public String saveTeam(Team team) {
      if (teamRepository.findByTeamNumber(team.getTeamNumber()).isPresent()) {
        return "A team with that team number already exists";
      }
      teamRepository.save(team);
      return "Team saved successfully";
    }

    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }
    public Optional<Team> getTeamById(UUID id) {
        return teamRepository.findById(id);

    }
    public String updateTeam(UUID id, Team details) {
        Optional<Team> opt = teamRepository.findById(id);
        if (opt.isEmpty()) {
            return "The team with that id does not exist";
        }
        Optional<Team> sameNumber = teamRepository.findByTeamNumber(details.getTeamNumber());
        if (sameNumber.isPresent() && !sameNumber.get().getId().equals(id)) {
            return "A team with that team number already exists";
        }
        Team team = opt.get();
        team.setTeamNumber(details.getTeamNumber());
        team.setName(details.getName());
        teamRepository.save(team);
        return "Team updated successfully";
    }
    public String deleteTeam(UUID id) {
        Optional<Team> opt = teamRepository.findById(id);
        if (opt.isEmpty()) {
            return "The team with that id does not exist";
        }
    
        boolean isFree = false;
        for (Team t : teamRepository.findFreeTeams()) {
            if (t.getId().equals(id)) {
                isFree = true;
            }
        }
        if (!isFree) {
            return "That team has a supervisor, change or delete the supervisor first";
        }
    teamRepository.delete(opt.get());
    return "Team deleted successfully";
    }

    public List<Team> getFreeTeams() {
        return teamRepository.findFreeTeams();
    }
}

